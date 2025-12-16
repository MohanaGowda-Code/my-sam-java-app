package com.example.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Map;

public class DynamicDBHandler implements RequestHandler<Map<String, Object>, String> {

    @Override
    public String handleRequest(Map<String, Object> event, Context context) {
        String tenantId = (String) event.getOrDefault("tenantId", "defaultTenant");
        String dbUri = System.getenv("DB_URI");
        String env = System.getenv("ENV");

        if (dbUri == null) {
            dbUri = "mongodb://localhost:27017"; // fallback
        }

        try (MongoClient client = MongoClients.create(dbUri)) {
            String dbName = tenantId + "_db";
            MongoDatabase db = client.getDatabase(dbName);

            Document doc = new Document("tenant", tenantId)
                    .append("environment", env)
                    .append("message", "Inserted dynamically for tenant: " + tenantId)
                    .append("timestamp", System.currentTimeMillis());

            db.getCollection("logs").insertOne(doc);
            return "✅ Data inserted for tenant: " + tenantId;
        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error: " + e.getMessage();
        }
    }
}