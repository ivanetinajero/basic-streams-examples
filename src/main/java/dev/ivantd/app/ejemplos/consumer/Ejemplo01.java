package dev.ivantd.app.ejemplos.consumer;

import java.util.function.Consumer;

/**
 * CONSUMER - EJEMPLO 01: Sintaxis básica de lambdas
 * 
 * ¿Qué es Consumer?
 * - Interfaz funcional que CONSUME un valor (lo recibe pero no devuelve nada)
 * - Método abstracto: void accept(T t)
 * - Se usa para EFECTOS SECUNDARIOS: imprimir, modificar, guardar, etc.
 * 
 * ENFOQUE: Comparar sintaxis tradicional vs lambda
 */
public class Ejemplo01 {
    
    public static void main(String[] args) {
        System.out.println("=== CONSUMER - SINTAXIS BÁSICA ===\n");
        
        // 🔴 FORMA TRADICIONAL: Clase anónima
        Consumer<String> consumidorTradicional = new Consumer<String>() {
            @Override
            public void accept(String mensaje) {
                System.out.println("Tradicional: " + mensaje);
            }
        };
        
        // 🟢 LAMBDA BÁSICA: La forma más simple
        Consumer<String> consumidorLambda = mensaje -> System.out.println("Lambda: " + mensaje);
        
        // 🟢 LAMBDA CON TIPOS EXPLÍCITOS: Más verbosa pero clara
        Consumer<String> consumidorLambdaTipado = (String mensaje) -> System.out.println("Lambda tipada: " + mensaje);
        
        // 🟢 LAMBDA CON LLAVES: Para múltiples líneas
        Consumer<String> consumidorLambdaCompleta = (mensaje) -> {
            // Puedes tener múltiples líneas aquí
            String mensajeMayuscula = mensaje.toUpperCase();
            System.out.println("Lambda completa: " + mensajeMayuscula);
        };
        
        // 🟢 METHOD REFERENCE: La forma más concisa
        Consumer<String> consumidorMethodRef = System.out::println;
        
        // PROBANDO TODOS LOS CONSUMERS
        String texto = "Hola Mundo";
        
        consumidorTradicional.accept(texto);     // Clase anónima
        consumidorLambda.accept(texto);          // Lambda simple
        consumidorLambdaTipado.accept(texto);    // Lambda con tipos
        consumidorLambdaCompleta.accept(texto);  // Lambda con llaves
        consumidorMethodRef.accept("Method Reference: " + texto);
        
        System.out.println("\n✨ KEY POINTS:");
        System.out.println("• Lambda básica: parametro -> accion");
        System.out.println("• Con llaves: parametro -> { acciones; }");
        System.out.println("• Method reference: Clase::metodo");
        System.out.println("• Consumer NO devuelve nada (void)");

    }
    
}