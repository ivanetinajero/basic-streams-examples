package dev.ivantd.app.ejemplos.consumer;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * CONSUMER - EJEMPLO 02: Consumer con colecciones y forEach
 * 
 * CONCEPTO CLAVE:
 * - forEach() es el método más común que usa Consumer
 * - Reemplaza los tradicionales bucles for/while
 * - Hace el código más funcional y legible
 * 
 * ENFOQUE: Evolución desde bucles tradicionales a lambdas
 */
public class Ejemplo02 {
    
    public static void main(String[] args) {
        System.out.println("=== CONSUMER CON COLECCIONES ===\n");
        
        List<String> nombres = Arrays.asList("Ana", "Carlos", "María", "Pedro", "Luis");
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        mostrarEvolucionBucles(nombres);
        ejemplosConNumeros(numeros);
        ejemplosConDiferentesTipos();
    }
    
    private static void mostrarEvolucionBucles(List<String> nombres) {
        System.out.println("1. Bucles con lambdas\n");
        
        // 🟢 LAMBDA CON forEach - METHOD REFERENCE
        System.out.println("\nLambda - Method reference:");
        nombres.forEach(System.out::println);
        
        // 🟢 LAMBDA CON forEach - EXPRESIÓN
        System.out.println("\nLambda - Expresión personalizada:");
        nombres.forEach(nombre -> System.out.println("👋 Hola " + nombre + "!"));
        
        System.out.println();
    }
    
    private static void ejemplosConNumeros(List<Integer> numeros) {
        System.out.println("2. OPERACIONES CON NÚMEROS\n");
        
        // Consumer para mostrar número y su cuadrado
        Consumer<Integer> mostrarCuadrado = n -> System.out.println(n + "² = " + (n * n));
        
        // Consumer para mostrar si es par o impar
        Consumer<Integer> mostrarParidad = numero -> {
            String tipo = (numero % 2 == 0) ? "PAR" : "IMPAR";
            System.out.println(numero + " es " + tipo);
        };
        
        // Consumer para análisis completo
        Consumer<Integer> analisisCompleto = num -> {
            System.out.printf("Número: %d | Cuadrado: %d | Tipo: %s%n", num, num * num, (num % 2 == 0) ? "PAR" : "IMPAR");
        };
        
        System.out.println("Cuadrados:");
        numeros.stream().forEach(mostrarCuadrado);
        
        System.out.println("\nParidad:");
        numeros.stream().forEach(mostrarParidad);
        
        System.out.println("\nAnálisis completo:");
        numeros.stream().forEach(analisisCompleto);

        System.out.println();
    }
    
    private static void ejemplosConDiferentesTipos() {
        System.out.println("3. CONSUMER CON DIFERENTES TIPOS\n");
        
        // Consumer<Double> para precios
        List<Double> precios = Arrays.asList(19.99, 25.50, 99.99, 5.00);
        Consumer<Double> formatearPrecio = precio -> System.out.printf("💰 $%.2f%n", precio);
        
        // Consumer<Boolean> para estados
        List<Boolean> estados = Arrays.asList(true, false, true, false);
        Consumer<Boolean> mostrarEstado = activo -> System.out.println(activo ? "✅ Activo" : "❌ Inactivo");
        
        System.out.println("Precios formateados:");
        precios.forEach(formatearPrecio);
        
        System.out.println("\nEstados:");
        estados.forEach(mostrarEstado);
        
    }

}