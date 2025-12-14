package org.hlanz;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class DatosEjemplo {
    
    public static void main(String[] args) {
        String uri = "mongodb://localhost:27017";
        
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            System.out.println("Conectado a MongoDB");
            
            // Verificar si la base de datos existe
            MongoDatabase database = mongoClient.getDatabase("EnemigosMongoDB");
            System.out.println("Base de datos: " + database.getName());
            
            // Verificar si la colección existe
            MongoCollection<Document> collection = database.getCollection("EnemigosJSON");
            System.out.println("Colección: " + collection.getNamespace());
            
            // Contar documentos
            long count = collection.countDocuments();
            System.out.println("Documentos en la colección: " + count);
            
            // Si está vacía, insertar datos de ejemplo
            if (count == 0) {
                System.out.println("Insertando datos de ejemplo...");
                
                Document enemigo1 = new Document("nombre", "Perro Sanxe")
                    .append("tipo", "Animal")
                    .append("peligrosidad", 3);
                    
                Document enemigo2 = new Document("nombre", "Alvise")
                    .append("tipo", "Humano")
                    .append("edad", 30)
                    .append("habilidades", java.util.Arrays.asList("Programar", "Enseñar"));
                    
                Document enemigo3 = new Document("nombre", "Coletas")
                    .append("tipo", "Humano")
                    .append("arma", "Espada")
                    .append("nivel", 25);
                
                collection.insertOne(enemigo1);
                collection.insertOne(enemigo2);
                collection.insertOne(enemigo3);
                
                System.out.println("3 documentos insertados");
                System.out.println("Nuevo total: " + collection.countDocuments());
            } else {
                // Mostrar los documentos existentes
                System.out.println("\nDocumentos existentes:");
                for (Document doc : collection.find()) {
                    System.out.println(doc.toJson());
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.err.println("¿Está MongoDB corriendo? Ejecuta: mongod");
        }
    }
}