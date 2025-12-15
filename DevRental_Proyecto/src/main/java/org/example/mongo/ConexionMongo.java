package org.example.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;
import org.example.modelo.Alquiler;

public class ConexionMongo {

    private static final MongoDatabase DB;

    static {
        MongoClient client = MongoClients.create(
                "mongodb+srv://gjmaisapanta_db_user:Gema12345@cluster0.kwalozo.mongodb.net/?appName=Cluster0"
        );
        DB = client.getDatabase("devrental");
    }

    public static void guardarAlquiler(Alquiler a) {

        MongoCollection<Document> col =
                DB.getCollection("alquileres");

        Document doc = new Document()
                .append("cliente", a.getCliente())
                .append("vehiculo", a.getVehiculo().getInfoDetallada())
                .append("dias", a.getDias())
                .append("total", a.getTotal())
                .append("fecha", a.getFecha().toString());

        col.insertOne(doc);
    }
}
