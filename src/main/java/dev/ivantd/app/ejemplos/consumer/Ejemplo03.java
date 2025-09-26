package dev.ivantd.app.ejemplos.consumer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import dev.ivantd.app.dto.Persona;

public class Ejemplo03 {

   static String filePath = "/home/itinajero/Desktop/registros-personas/1m-registros-personas.txt";

   public static void main(String[] args) {

      // Mostrar info inicial de JVM
      mostrarInfoMemoria("INICIO");
      
      // Agregar métricas de rendimiento
      Runtime runtime = Runtime.getRuntime();
      long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
      long startTime = System.currentTimeMillis();

      List<String> lineas = leerArchivo();
      log("Total líneas leídas: " + lineas.size());
      // Aquí podrías usar un Consumer para procesar cada línea si lo deseas
      List<Persona> personas = lineas.stream()
         //.limit(1000)
         .map(text -> parsearLinea(text))
         .toList();
      log("Total List<Persona>: " + personas.size());

      long endTime = System.currentTimeMillis();
      long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
      log("⏱️Tiempo de conversión: " + (endTime - startTime) + " ms");
      log("💾 Memoria usada: " + (memoryAfter - memoryBefore) / 1024 / 1024 + " MB");
      
      // Mostrar estado final de memoria
      mostrarInfoMemoria("FINAL");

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
         campos[8]  // pais
      );
   }

   /**
    * Muestra información detallada de memoria de la JVM
    */
   private static void mostrarInfoMemoria(String momento) {
      Runtime runtime = Runtime.getRuntime();
      
      // Convertir bytes a MB para mejor legibilidad
      long maxMemory = runtime.maxMemory() / 1024 / 1024;        // Máximo heap
      long totalMemory = runtime.totalMemory() / 1024 / 1024;    // Heap actual asignado
      long freeMemory = runtime.freeMemory() / 1024 / 1024;      // Memoria libre en heap actual
      long usedMemory = totalMemory - freeMemory;                // Memoria usada
      long availableMemory = maxMemory - usedMemory;             // Memoria disponible total
      
      log("🖥️  === MEMORIA JVM - " + momento + " ===");
      log("📊 Heap Máximo (Xmx):     " + maxMemory + " MB");
      log("📈 Heap Actual Asignado:  " + totalMemory + " MB");
      log("💾 Memoria Usada:         " + usedMemory + " MB");
      log("🆓 Memoria Libre (heap):   " + freeMemory + " MB");
      log("✅ Memoria Disponible:     " + availableMemory + " MB");
      log("📏 Uso del Heap:          " + String.format("%.1f%%", (usedMemory * 100.0 / maxMemory)));
      log("");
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