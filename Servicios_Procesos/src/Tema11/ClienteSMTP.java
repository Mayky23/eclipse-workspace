package Tema11;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import java.util.Properties;

/*
 * Envía un correo de prueba a uno mismo. El correo y la contraseña no se escriben en el
 * código: se leen de las variables de entorno CORREO_USUARIO y CORREO_CLAVE.
 * En Gmail hace falta una contraseña de aplicación: https://myaccount.google.com/apppasswords
 */
public class ClienteSMTP {
    public static void main(String[] args) {
        String usuario = System.getenv("CORREO_USUARIO");
        String clave = System.getenv("CORREO_CLAVE");
        if (usuario == null || clave == null) {
            System.err.println("Define las variables de entorno CORREO_USUARIO y CORREO_CLAVE.");
            return;
        }

        // Configurar las propiedades para la sesión
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        // Sin cifrado no se envía la contraseña
        properties.put("mail.smtp.starttls.required", "true");

        // Crear una sesión de correo electrónico
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(usuario, clave);
            }
        });

        try {
            // Crear un mensaje de correo electrónico
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(usuario));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(usuario));
            message.setSubject("IMPORTANTE");
            message.setText("Hola :) ");

            // Enviar el mensaje
            Transport.send(message);

            System.out.println("Correo electrónico enviado con éxito.");
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
