package ServerPeliculas;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import javax.swing.*;

public class ClienteDatosPeli extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField tfNombre, tfAnio, tfDuracion, tfNota;
    private JButton btnEnviar;
    private ObjectOutputStream salida;
    private Socket cliente;
    

    public ClienteDatosPeli(Socket cliente) {
        this.cliente = cliente;

        setTitle("Cliente - Datos Película");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(new GridLayout(5, 2));

        tfNombre = new JTextField();
        tfAnio = new JTextField();
        tfDuracion = new JTextField();
        tfNota = new JTextField();
        btnEnviar = new JButton("Enviar");
        btnEnviar.setBackground(Color.GREEN);
        btnEnviar.setFont(new Font("Arial Black", Font.BOLD, 14));

        JLabel label = new JLabel("Nombre de la película:");
        label.setFont(new Font("Arial Black", Font.BOLD, 14));
        getContentPane().add(label);
        getContentPane().add(tfNombre);
        JLabel label_1 = new JLabel("Año de lanzamiento:");
        label_1.setFont(new Font("Arial Black", Font.BOLD, 14));
        getContentPane().add(label_1);
        getContentPane().add(tfAnio);
        JLabel label_2 = new JLabel("Duración en minutos:");
        label_2.setFont(new Font("Arial Black", Font.BOLD, 14));
        getContentPane().add(label_2);
        getContentPane().add(tfDuracion);
        JLabel label_3 = new JLabel("Nota (1 al 10):");
        label_3.setFont(new Font("Arial Black", Font.BOLD, 14));
        getContentPane().add(label_3);
        getContentPane().add(tfNota);
        getContentPane().add(btnEnviar);

        btnEnviar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                enviarPelicula();
            }
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void enviarPelicula() {
        String nombre = tfNombre.getText().trim();
        int anio, duracion, nota;
        try {
            anio = Integer.parseInt(tfAnio.getText().trim());
            duracion = Integer.parseInt(tfDuracion.getText().trim());
            nota = Integer.parseInt(tfNota.getText().trim());
        } catch (NumberFormatException nfe) {
            avisar("El año, la duración y la nota deben ser números enteros.");
            return;
        }
        if (nombre.isEmpty() || anio <= 0 || duracion < 20 || nota < 1 || nota > 10) {
            avisar("Escribe el nombre, un año válido, una duración de al menos 20 minutos y una nota del 1 al 10.");
            return;
        }

        Pelicula pelicula = new Pelicula(nombre, anio, duracion, nota);
        try {
            // Un solo flujo por conexión: así se pueden enviar varias películas seguidas
            if (salida == null) {
                salida = new ObjectOutputStream(cliente.getOutputStream());
            }
            salida.writeObject(pelicula);
            salida.flush();
            System.out.println("Pelicula enviada: " + pelicula);
            JOptionPane.showMessageDialog(this, "Película enviada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al enviar la película.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void avisar(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Datos inválidos", JOptionPane.WARNING_MESSAGE);
    }

    private void limpiarCampos() {
        tfNombre.setText("");
        tfAnio.setText("");
        tfDuracion.setText("");
        tfNota.setText("");
    }
}
