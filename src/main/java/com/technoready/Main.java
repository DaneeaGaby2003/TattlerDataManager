package com.technoready;

import com.mongodb.WriteConcern;
import com.mongodb.client.*;
import org.bson.Document;

public class Main {
    public static void main(String[] args) {
        String uri = "mongodb://localhost:27017";
        try (MongoClient client = MongoClients.create(uri)) {

            // 1) Abre DB exacta
            MongoDatabase db = client.getDatabase("tattler_local");
            System.out.println("DB => " + db.getName());

            // 2) Lista colecciones para validar
            for (String name : db.listCollectionNames()) {
                System.out.println("COL => " + name);
            }

            // 3) Obtén la coleión con write concern explícito
            MongoCollection<Document> reviews =
                    db.getCollection("reviews").withWriteConcern(WriteConcern.W1);

            // 4) Inserta
            Document doc = new Document("user", "Daneea")
                    .append("comment", "First local connection!")
                    .append("rating", 5);
            reviews.insertOne(doc);

            // 5) Cuenta y muestra documentos
            long count = reviews.countDocuments();
            System.out.println("COUNT => " + count);
            for (Document d : reviews.find()) {
                System.out.println("DOC => " + d.toJson());
            }

            System.out.println("✅ Insert OK en tattler_local.reviews");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
