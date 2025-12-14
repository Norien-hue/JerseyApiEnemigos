package org.hlanz.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
public class JsonEnemigos {

    @GET
    @Produces(MediaType.TEXT_HTML)
    public String getHomePage() {
        return "<html>" +
               "<head><title>Servidor REST Jersey + MongoDB</title></head>" +
               "<body>" +
               "<h1>Servidor REST funcionando</h1>" +
               "<li><a href='/api/enemigos'>/api/enemigos</a> - JSON de enemigos desde MongoDB</li>" +
               "</body>" +
               "</html>";
    }
}