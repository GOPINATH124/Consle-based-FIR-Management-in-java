package com.police.fir;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * MongoDB Database Connection Manager
 */
public class DatabaseConnection {
    private static MongoClient mongoClient = null;
    private static MongoDatabase database = null;
    private static Properties props = new Properties();
    
    // Load database configuration
    static {
        try {
            FileInputStream fis = new FileInputStream("config.properties");
            props.load(fis);
            fis.close();
        } catch (IOException e) {
            System.err.println("Error loading config.properties: " + e.getMessage());
            System.err.println("Please ensure config.properties exists in the project root directory.");
        }
    }
    
    /**
     * Get MongoDB database instance
     */
    public static MongoDatabase getDatabase() {
        try {
            if (mongoClient == null) {
                String connectionString = props.getProperty("db.connectionString");
                String databaseName = props.getProperty("db.name");
                
                // Create MongoDB client
                mongoClient = MongoClients.create(connectionString);
                database = mongoClient.getDatabase(databaseName);
                
                System.out.println("MongoDB connected successfully!");
            }
        } catch (Exception e) {
            System.err.println("MongoDB connection failed!");
            System.err.println("Please check your database configuration in config.properties");
            e.printStackTrace();
        }
        return database;
    }
    
    /**
     * Get MongoDB client instance
     */
    public static MongoClient getClient() {
        if (mongoClient == null) {
            getDatabase(); // Initialize connection
        }
        return mongoClient;
    }
    
    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (mongoClient != null) {
                mongoClient.close();
                System.out.println("MongoDB connection closed.");
            }
        } catch (Exception e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
    
    /**
     * Test database connection
     */
    public static boolean testConnection() {
        try {
            MongoDatabase db = getDatabase();
            if (db != null) {
                // Try to execute a simple command to verify connection
                db.listCollectionNames().first();
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
