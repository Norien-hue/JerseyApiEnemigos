package org.hlanz.cliente;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.Response;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ClientePool {
    
    private static final String SERVER_URL = "http://localhost:8080/api/enemigos";
    private static final int NUM_HILOS = 5;
    private static final int SOLICITUDES_POR_HILO = 3;
    
    public static void main(String[] args) {
        System.out.println("Iniciando cliente con pool de " + NUM_HILOS + " hilos...");
        
        // Crear el pool de hilos
        ExecutorService executor = Executors.newFixedThreadPool(NUM_HILOS);
        
        // Enviar tareas a cada hilo
        for (int i = 1; i <= NUM_HILOS; i++) {
            final int idHilo = i;
            executor.submit(() -> realizarConexiones(idHilo));
        }
        
        // Iniciar cierre ordenado del executor
        executor.shutdown();
        
        try {
            // Esperar a que todos los hilos terminen (máximo 1 minuto)
            if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                System.out.println("Timeout: Algunos hilos no terminaron a tiempo");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            System.err.println("Interrupción durante la espera de los hilos: " + e.getMessage());
            executor.shutdownNow();
        }
        
        System.out.println("Cliente finalizado.");
    }
    
    private static void realizarConexiones(int idHilo) {
        Client client = ClientBuilder.newClient();

        try {
            for (int i = 1; i <= SOLICITUDES_POR_HILO; i++) {
                long tiempoInicio = System.currentTimeMillis();

                // Realizar la petición GET
                Response response = client.target(SERVER_URL)
                        .request()
                        .get();

                long tiempoFin = System.currentTimeMillis();

                // Obtener la respuesta como String
                String respuestaJson = response.readEntity(String.class);

                // Mostrar información de la respuesta
                System.out.println(String.format(
                        "Hilo %d - Solicitud %d: Código %d - Tiempo %dms",
                        idHilo, i, response.getStatus(), (tiempoFin - tiempoInicio)
                ));

                // Mostrar parte del contenido (primeros 100 caracteres)
                if (respuestaJson.length() > 0 && !respuestaJson.equals("[]")) {
                    int mostrarHasta = Math.min(100, respuestaJson.length());
                    System.out.println("  Datos: " + respuestaJson.substring(0, mostrarHasta) +
                            (respuestaJson.length() > 100 ? "..." : ""));
                } else {
                    System.out.println("  Datos: [] (vacío)");
                }

                // Pequeña pausa entre solicitudes para ver mejor la concurrencia
                Thread.sleep(100);
            }
        } catch (Exception e) {
            System.err.println("Error en hilo " + idHilo + ": " + e.getMessage());
        } finally {
            client.close();
        }
    }
}