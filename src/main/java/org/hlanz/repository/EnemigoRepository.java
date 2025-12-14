package org.hlanz.repository;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class EnemigoRepository {
    
    private static final String URI = "mongodb://localhost:27017";
    private static final String DATABASE = "EnemigosMongoDB";
    private static final String COLLECTION = "EnemigosJSON";
    
    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;
    
    public EnemigoRepository() {
        this.mongoClient = MongoClients.create(URI);
        this.database = mongoClient.getDatabase(DATABASE);
        this.collection = database.getCollection(COLLECTION);
    }
    
    public List<Document> obtenerTodos() {
        List<Document> enemigos = new ArrayList<>();
        
        // Obtener todos los documentos de la colección
        for (Document doc : collection.find()) {
            enemigos.add(doc);
        }
        
        return enemigos;
    }
    
    public void cerrarConexion() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}