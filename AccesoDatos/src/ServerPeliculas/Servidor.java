package ServerPeliculas;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;

import org.bson.Document;

import com.mongodb.MongoClient;
import com.mongodb.client.MongoCollection;

/*
 * Recibe películas de los clientes y guarda su nota media en MongoDB.
 * Necesita el driver de MongoDB (mongo-java-driver 3.12) y MongoDB en marcha en este equipo.
 */
public class Servidor {

    // No puede ser el 27017: es el puerto de MongoDB
    static final int PUERTO = 20001;

    private final MongoCollection<Document> collection;

    public Servidor(MongoCollection<Document> collection) {
        this.collection = collection;
    }

    public static void main(String[] args) throws IOException {
        try (MongoClient mongoClient = new MongoClient("localhost", 27017)) {
            new Servidor(mongoClient.getDatabase("cine").getCollection("peliculas")).escuchar();
        }
    }

    public void escuchar() throws IOException {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor esperando conexiones en el puerto " + PUERTO + "...");
            while (true) {
                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado desde " + cliente.getInetAddress().getHostName());
                // Un hilo por cliente: uno que tarda no hace esperar a los demás
                new Thread(() -> manejarConexion(cliente)).start();
            }
        }
    }

    private void manejarConexion(Socket cliente) {
        try (cliente; ObjectInputStream entrada = new ObjectInputStream(cliente.getInputStream())) {
            while (true) {
                Pelicula pelicula = (Pelicula) entrada.readObject();
                System.out.println("Pelicula recibida: " + pelicula);
                guardar(pelicula);
            }
        } catch (EOFException ex) {
            System.out.println("Cliente desconectado.");
        } catch (IOException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }
    }

    // Inserta la película o, si ya existe, suma el voto y recalcula la media
    private synchronized void guardar(Pelicula pelicula) {
        Document filtro = new Document("nombre", pelicula.getNombre());
        Document found = collection.find(filtro).first();
        if (found != null) {
            int votos = found.getInteger("votos") + 1;
            int notaTotal = found.getInteger("notaTotal") + pelicula.getNota();
            collection.updateOne(filtro, new Document("$set", new Document("notaMedia", (double) notaTotal / votos)
                    .append("votos", votos).append("notaTotal", notaTotal)));
        } else {
            collection.insertOne(new Document("nombre", pelicula.getNombre())
                    .append("anio", pelicula.getAnio())
                    .append("duracion", pelicula.getDuracion())
                    .append("notaMedia", (double) pelicula.getNota())
                    .append("votos", 1)
                    .append("notaTotal", pelicula.getNota()));
        }
    }
}
