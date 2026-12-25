package Tema2;

import java.io.IOException;
import java.io.Reader;
import java.io.StreamTokenizer;
import java.nio.file.Files;
import java.nio.file.Paths;

/*
 * Busca en un archivo las edades: los números que van seguidos de la palabra "años".
 * El archivo se indica al ejecutar el programa; si no, se usa lista.html.
 */
public class BuscaNumeros {
    public static void main(String[] args) {
        String rutaArchivo = args.length > 0 ? args[0] : "lista.html";

        // El archivo se cierra solo al salir del try
        try (Reader archivo = Files.newBufferedReader(Paths.get(rutaArchivo))) {
            StreamTokenizer tokenizer = new StreamTokenizer(archivo);

            // Define los caracteres que serán considerados números
            tokenizer.parseNumbers();
            // Por defecto, / empieza un comentario y las comillas un texto: en un HTML se saltaría media línea
            tokenizer.ordinaryChar('/');
            tokenizer.ordinaryChar('"');
            tokenizer.ordinaryChar('\'');

            // Recuerda si el token anterior era un número: así "3 25 años" encuentra el 25
            boolean anteriorEsNumero = false;
            double anterior = 0;
            while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {
                if (anteriorEsNumero && tokenizer.ttype == StreamTokenizer.TT_WORD && tokenizer.sval.equals("años")) {
                    System.out.println("Edad encontrada: " + (int) anterior);
                }
                anteriorEsNumero = tokenizer.ttype == StreamTokenizer.TT_NUMBER;
                anterior = tokenizer.nval;
            }
        } catch (IOException e) {
            System.err.println("No se puede leer " + rutaArchivo + ": " + e);
        }
    }
}
