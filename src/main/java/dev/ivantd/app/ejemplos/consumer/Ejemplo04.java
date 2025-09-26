package dev.ivantd.app.ejemplos.consumer;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import dev.ivantd.app.dto.Persona;

public class Ejemplo04 {

   static String filePath = "/home/itinajero/Desktop/registros-personas/1m-registros-personas.txt";

   public static void main(String[] args) {

      long startTime = System.currentTimeMillis();

      List<String> lineas = leerArchivo();
      log("Total líneas leídas: " + lineas.size());
      // Aquí podrías usar un Consumer para procesar cada línea si lo deseas
      Stream<Persona> streamPersonas = lineas.stream()
            .map(text -> parsearLinea(text))
            .filter(p -> p.email().endsWith("gmail.com"));

      try (OutputStream os = Files.newOutputStream(
            Paths.get("/home/itinajero/Desktop/registros-personas/nombres-emails.txt"),
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND)) {

         streamPersonas.forEach(p -> {
            try {
               int edad = LocalDate.now().getYear() - p.fechaNacimiento().getYear();
               String linea = p.nombre() + " " + p.apellido() + ", " + p.email() + ", " + edad + ", " + p.fechaNacimiento() + System.lineSeparator();
               os.write(linea.getBytes());
            } catch (IOException e) {
               log("❌ Error al escribir archivo: " + e.getMessage());
            }
         });

      } catch (IOException e) {
         log("❌ Error al abrir archivo para escritura: " + e.getMessage());
      }

      long endTime = System.currentTimeMillis();
      log("⏱️Tiempo de procesamiento: " + (endTime - startTime) + " ms");

   }

   private static Persona parsearLinea(String linea) {
      String[] campos = linea.split(",");
      return new Persona(
            campos[0], // nombre
            campos[1], // apellido
            campos[2], // email
            LocalDate.parse(campos[3]), // fechaNacimiento
            campos[4], // estadoCivil
            campos[5], // profesion
            Double.parseDouble(campos[6]), // salario
            Double.parseDouble(campos[7]), // peso
            campos[8] // pais
      );
   }

   private static List<String> leerArchivo() {
      try {
         // 🟢 LEER EL ARCHIVO CON STREAM Y CONVERTIR A LIST
         List<String> lineas = Files.lines(Paths.get(filePath)).collect(Collectors.toList());
         log("✅ Archivo leído exitosamente con Files.lines()");
         return lineas;
      } catch (IOException e) {
         log("❌ Error al leer archivo: " + e.getMessage());
      }
      return List.of();
   }

   private static void log(String message) {
      String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date());
      System.out.println("[" + timestamp + "] " + message);
   }

}