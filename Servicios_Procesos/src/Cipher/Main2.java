package Cipher;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;

/*
 * Cifra y descifra un mensaje con AES en modo GCM.
 * Con "AES" a secas, Java usa el modo ECB, que no es seguro: dos bloques iguales dan
 * el mismo resultado. GCM usa un IV distinto cada vez y detecta si alguien cambia el mensaje.
 */
public class Main2 {

    private static final String ALGORITMO = "AES/GCM/NoPadding";
    private static final int BYTES_IV = 12;
    private static final int BITS_ETIQUETA = 128;

    public static void main(String[] args) {
        try {
            // Generar una clave AES
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(256);
            Key clave = keyGen.generateKey();

            String mensajeOriginal = "¡Hola, mundo!";
            String mensajeCifrado = cifrarMensaje(mensajeOriginal, clave);
            String mensajeDescifrado = descifrarMensaje(mensajeCifrado, clave);

            System.out.println("Mensaje original: " + mensajeOriginal);
            System.out.println("Mensaje cifrado: " + mensajeCifrado);
            System.out.println("Mensaje descifrado: " + mensajeDescifrado);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Devuelve el IV seguido del mensaje cifrado, en Base64
    public static String cifrarMensaje(String mensaje, Key clave) throws Exception {
        byte[] iv = new byte[BYTES_IV];
        new SecureRandom().nextBytes(iv);

        Cipher cifrador = Cipher.getInstance(ALGORITMO);
        cifrador.init(Cipher.ENCRYPT_MODE, clave, new GCMParameterSpec(BITS_ETIQUETA, iv));
        byte[] cifrado = cifrador.doFinal(mensaje.getBytes(StandardCharsets.UTF_8));

        byte[] todo = Arrays.copyOf(iv, iv.length + cifrado.length);
        System.arraycopy(cifrado, 0, todo, iv.length, cifrado.length);
        return Base64.getEncoder().encodeToString(todo);
    }

    public static String descifrarMensaje(String mensajeCifrado, Key clave) throws Exception {
        byte[] todo = Base64.getDecoder().decode(mensajeCifrado);

        Cipher cifrador = Cipher.getInstance(ALGORITMO);
        cifrador.init(Cipher.DECRYPT_MODE, clave, new GCMParameterSpec(BITS_ETIQUETA, todo, 0, BYTES_IV));
        return new String(cifrador.doFinal(todo, BYTES_IV, todo.length - BYTES_IV), StandardCharsets.UTF_8);
    }
}
