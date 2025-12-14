package org.hlanz.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.bson.Document;
import org.hlanz.repository.EnemigoRepository;

import java.util.List;

@Path("/enemigos")
public class MessageExample {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEnemigos() {
        try {
            EnemigoRepository repository = new EnemigoRepository();
            List<Document> enemigos = repository.obtenerTodos();
            repository.cerrarConexion();
            
            // Convertir documentos a JSON
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < enemigos.size(); i++) {
                json.append(enemigos.get(i).toJson());
                if (i < enemigos.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]");
            
            return Response.ok(json.toString()).build();
            
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @Path("/message")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String sayPlainTextHello() {
        return "Hello Jersey";
    }

    @Path("/message")
    @GET
    @Produces(MediaType.TEXT_XML)
    public String sayXMLHello() {
        return "<?xml version=\"1.0\"?>" + "<hello> Hello Jersey" + "</hello>";
    }

    @Path("/message")
    @GET
    @Produces(MediaType.TEXT_HTML)
    public String sayHtmlHello() {
        return "<html> " + "<title>" + "Hello Jersey" + "</title>"
                + "<body><h1>" + "Hello Jersey" + "</body></h1>" + "</html> ";
    }

    @Path("/message")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String sayJsonHello() {
        return "{\"greeting\": \"Hello\", \"framework\": \"Jersey\"}";
    }
}