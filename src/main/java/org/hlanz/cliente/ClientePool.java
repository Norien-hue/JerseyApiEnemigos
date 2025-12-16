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
        
        // cerrar todo (esperando por supuesto)
        executor.shutdown();
        
        try {
            // esperar a que terminen los hilos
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

                // realizar la petición GET
                Response response = client.target(SERVER_URL)
                        .request()
                        .get();

                long tiempoFin = System.currentTimeMillis();

                // la primera vez en mi vida que veo lo de .class
                String respuestaJson = response.readEntity(String.class);

                System.out.println("Hilo " + idHilo + " - Solicitud " + i + 
                                   ": Código " + response.getStatus() + 
                                   " - Tiempo " + (tiempoFin - tiempoInicio) + "ms");

                System.out.println(respuestaJson);

                Thread.sleep(300);
            }
        } catch (Exception e) {
            System.err.println("Error en hilo " + idHilo + ": " + e.getMessage());
        } finally {
            client.close();
        }
    }
}