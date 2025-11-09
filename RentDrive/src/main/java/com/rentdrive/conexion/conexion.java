/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rentdrive.conexion;

/**
 *
 * @author nlc
 */
    
/*
import com.mongodb.MongoClient;
import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoDatabase;

public class conexion {

    private static MongoDatabase database;  // Base de datos MongoDB
    private static MongoClient mongoClient; // Cliente para conectar

    // Método para establecer la conexión
    public static MongoDatabase conectar() {
        try {
            // Cambia la URL si usas MongoDB Atlas o un puerto diferente
            MongoClientURI uri = new MongoClientURI("mongodb://localhost:27017");
            mongoClient = new MongoClient(uri);
            
            // Nombre de la base de datos que estás usando
            database = mongoClient.getDatabase("rentaldb");

            System.out.println("✅ Conexión exitosa a MongoDB");
        } catch (Exception e) {
            System.err.println("❌ Error al conectar con MongoDB: " + e.getMessage());
        }
        return database;
    }

    // Método para cerrar la conexión
    public static void cerrarConexion() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("🔒 Conexión cerrada.");
        }
    }

    // Getter para obtener la base de datos actual
    public static MongoDatabase getDatabase() {
        if (database == null) {
            conectar();
        }
        return database;
    }
}
*/