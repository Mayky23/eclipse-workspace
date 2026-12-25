package OrganizadorTareas;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;

/*
 * Tablero de tareas con tres columnas por categoría. Las tareas se mueven arrastrándolas
 * y se borran con la tecla Supr. No se guardan al cerrar el programa.
 */
public class OrganizadorTareasApp extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final String[] CATEGORIAS = {"Proyecto Personal", "Trabajo", "Estudio"};
    private static final String[] COLUMNAS = {"Tareas", "Realizando", "Realizadas"};

    // Tareas de cada categoría y columna
    private final DefaultListModel<String>[][] modelos;
    private final JList<String>[] listas;
    private final JComboBox<String> categoriasComboBox = new JComboBox<>(CATEGORIAS);
    private final JTextField nuevaTareaTextField = new JTextField(20);

    @SuppressWarnings("unchecked")
    public OrganizadorTareasApp() {
        setTitle("Organizador de Tareas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);

        modelos = new DefaultListModel[CATEGORIAS.length][COLUMNAS.length];
        for (int i = 0; i < CATEGORIAS.length; i++) {
            for (int j = 0; j < COLUMNAS.length; j++) {
                modelos[i][j] = new DefaultListModel<>();
            }
        }
        listas = new JList[COLUMNAS.length];

        add(crearPanelCategoria(), BorderLayout.NORTH);
        add(crearPanelListas(), BorderLayout.CENTER);
        add(crearPanelNuevaTarea(), BorderLayout.SOUTH);
        mostrarCategoria();
    }

    private JPanel crearPanelCategoria() {
        categoriasComboBox.addActionListener(e -> mostrarCategoria());
        JPanel panel = new JPanel();
        panel.add(new JLabel("Seleccione una categoría: "));
        panel.add(categoriasComboBox);
        return panel;
    }

    private JPanel crearPanelListas() {
        JPanel panel = new JPanel(new GridLayout(1, COLUMNAS.length));
        for (int i = 0; i < COLUMNAS.length; i++) {
            JList<String> lista = new JList<>();
            lista.setBorder(BorderFactory.createTitledBorder(COLUMNAS[i]));
            lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            lista.setDragEnabled(true);
            lista.setDropMode(DropMode.INSERT);
            lista.setTransferHandler(new MoverTarea());
            lista.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_DELETE && !lista.isSelectionEmpty()) {
                        modelo(lista).remove(lista.getSelectedIndex());
                    }
                }
            });
            listas[i] = lista;
            panel.add(new JScrollPane(lista));
        }
        return panel;
    }

    private JPanel crearPanelNuevaTarea() {
        JButton boton = new JButton("Crear Tarea");
        boton.addActionListener(e -> agregarTarea());
        nuevaTareaTextField.addActionListener(e -> agregarTarea()); // Intro también la crea
        JPanel panel = new JPanel();
        panel.add(nuevaTareaTextField);
        panel.add(boton);
        return panel;
    }

    private void mostrarCategoria() {
        int categoria = categoriasComboBox.getSelectedIndex();
        for (int i = 0; i < listas.length; i++) {
            listas[i].setModel(modelos[categoria][i]);
        }
    }

    private void agregarTarea() {
        String tarea = nuevaTareaTextField.getText().trim();
        if (!tarea.isEmpty()) {
            modelo(listas[0]).addElement(tarea);
            nuevaTareaTextField.setText("");
        }
    }

    private static DefaultListModel<String> modelo(JList<String> lista) {
        return (DefaultListModel<String>) lista.getModel();
    }

    /** Mueve una tarea de una lista a otra, o de sitio dentro de la misma, al arrastrarla. */
    private static class MoverTarea extends TransferHandler {
        private static final long serialVersionUID = 1L;

        @Override
        public int getSourceActions(JComponent c) {
            return MOVE;
        }

        @Override
        @SuppressWarnings("unchecked")
        protected Transferable createTransferable(JComponent c) {
            JList<String> lista = (JList<String>) c;
            return lista.isSelectionEmpty() ? null : new Tarea(modelo(lista), lista.getSelectedIndex());
        }

        @Override
        public boolean canImport(TransferSupport support) {
            return support.isDrop() && support.isDataFlavorSupported(Tarea.FLAVOR);
        }

        @Override
        @SuppressWarnings("unchecked")
        public boolean importData(TransferSupport support) {
            if (!canImport(support)) {
                return false;
            }
            try {
                Tarea tarea = (Tarea) support.getTransferable().getTransferData(Tarea.FLAVOR);
                DefaultListModel<String> destino = modelo((JList<String>) support.getComponent());
                int posicion = ((JList.DropLocation) support.getDropLocation()).getIndex();
                tarea.moverA(destino, posicion);
                return true;
            } catch (UnsupportedFlavorException | IOException e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /** La tarea que se arrastra: de qué lista sale y en qué posición estaba. */
    static class Tarea implements Transferable {
        static final DataFlavor FLAVOR = new DataFlavor(
                DataFlavor.javaJVMLocalObjectMimeType + ";class=" + Tarea.class.getName(), "Tarea");

        private final DefaultListModel<String> origen;
        private final int indice;

        Tarea(DefaultListModel<String> origen, int indice) {
            this.origen = origen;
            this.indice = indice;
        }

        void moverA(DefaultListModel<String> destino, int posicion) {
            if (posicion < 0) {
                posicion = destino.size();
            }
            String texto = origen.remove(indice);
            // Al quitarla de la misma lista, lo que había debajo sube un puesto
            if (destino == origen && indice < posicion) {
                posicion--;
            }
            destino.add(posicion, texto);
        }

        @Override
        public DataFlavor[] getTransferDataFlavors() {
            return new DataFlavor[]{FLAVOR};
        }

        @Override
        public boolean isDataFlavorSupported(DataFlavor flavor) {
            return FLAVOR.equals(flavor);
        }

        @Override
        public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException {
            if (!isDataFlavorSupported(flavor)) {
                throw new UnsupportedFlavorException(flavor);
            }
            return this;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OrganizadorTareasApp().setVisible(true));
    }
}
