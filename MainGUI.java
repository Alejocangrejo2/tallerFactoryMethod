import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MainGUI {

    static JTextArea consola = new JTextArea();

    public static void main(String[] args) {

        JFrame ventana = new JFrame("Procesador de Documentos");
        ventana.setSize(600,500);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new BorderLayout());

        // COLORES
        Color fondo = new Color(245,245,245);
        Color botonColor = new Color(46,204,113);

        // PANEL PRINCIPAL
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));
        panel.setBackground(fondo);

        // TITULO
        JLabel titulo = new JLabel("Sistema de Procesamiento de Documentos");
        titulo.setFont(new Font("Arial",Font.BOLD,20));
        titulo.setHorizontalAlignment(JLabel.CENTER);

        JLabel autor = new JLabel("GlobalDocs Solutions");
        autor.setHorizontalAlignment(JLabel.CENTER);

        // COMBOS
        String[] tipos = {"Factura","Contrato","Reporte","Certificado","Declaracion"};
        JComboBox<String> comboTipo = new JComboBox<>(tipos);

        String[] paises = {"Colombia","Mexico","Argentina"};
        JComboBox<String> comboPais = new JComboBox<>(paises);

        JTextField campoArchivo = new JTextField();

        // BOTONES
        JButton botonBuscar = new JButton("Buscar archivo");
        JButton botonProcesar = new JButton("Procesar archivo");
        JButton botonLote = new JButton("Procesar lote");

        botonBuscar.setBackground(botonColor);
        botonProcesar.setBackground(botonColor);
        botonLote.setBackground(botonColor);

        botonBuscar.setForeground(Color.WHITE);
        botonProcesar.setForeground(Color.WHITE);
        botonLote.setForeground(Color.WHITE);

        // CONSOLA
        consola.setEditable(false);
        consola.setBackground(new Color(230,230,230));

        // BUSCAR ARCHIVO
        botonBuscar.addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();

            int opcion = chooser.showOpenDialog(null);

            if(opcion == JFileChooser.APPROVE_OPTION){

                File archivo = chooser.getSelectedFile();
                campoArchivo.setText(archivo.getName());

            }

        });

        // PROCESAR UNO
        botonProcesar.addActionListener(e -> {

            try{

                String tipo = comboTipo.getSelectedItem().toString();
                String pais = comboPais.getSelectedItem().toString();
                String archivo = campoArchivo.getText();

                validarFormato(archivo);

                DocumentProcessor procesador =
                        DocumentFactory.crearProcesador(tipo);

                procesador.procesar(archivo,pais);

                consola.append("Procesado: "+archivo+" | "+pais+"\n");

            }catch(Exception ex){

                JOptionPane.showMessageDialog(null,ex.getMessage());

            }

        });

        // PROCESAR LOTE
        botonLote.addActionListener(e -> {

            try{

                String tipo = comboTipo.getSelectedItem().toString();
                String pais = comboPais.getSelectedItem().toString();

                JFileChooser chooser = new JFileChooser();
                chooser.setMultiSelectionEnabled(true);

                int opcion = chooser.showOpenDialog(null);

                if(opcion == JFileChooser.APPROVE_OPTION){

                    File[] archivos = chooser.getSelectedFiles();

                    DocumentProcessor procesador =
                            DocumentFactory.crearProcesador(tipo);

                    for(File f : archivos){

                        String nombre = f.getName();

                        validarFormato(nombre);

                        procesador.procesar(nombre,pais);

                        consola.append("Procesado lote: "+nombre+" | "+pais+"\n");

                    }

                }

            }catch(Exception ex){

                JOptionPane.showMessageDialog(null,ex.getMessage());

            }

        });

        // PANEL BOTONES
        JPanel botones = new JPanel();
        botones.setBackground(fondo);

        botones.add(botonBuscar);
        botones.add(botonProcesar);
        botones.add(botonLote);

        // AGREGAR COMPONENTES
        panel.add(titulo);
        panel.add(autor);
        panel.add(new JLabel("Tipo de documento"));
        panel.add(comboTipo);
        panel.add(new JLabel("Pais"));
        panel.add(comboPais);
        panel.add(campoArchivo);

        ventana.add(panel,BorderLayout.NORTH);
        ventana.add(botones,BorderLayout.CENTER);
        ventana.add(new JScrollPane(consola),BorderLayout.SOUTH);

        ventana.getContentPane().setBackground(fondo);

        ventana.setVisible(true);

    }

    public static void validarFormato(String archivo){

        if(!(archivo.endsWith(".pdf") ||
                archivo.endsWith(".doc") ||
                archivo.endsWith(".docx") ||
                archivo.endsWith(".md") ||
                archivo.endsWith(".csv") ||
                archivo.endsWith(".txt") ||
                archivo.endsWith(".xlsx"))) {

            throw new IllegalArgumentException("Formato de archivo no soportado");

        }

    }

}