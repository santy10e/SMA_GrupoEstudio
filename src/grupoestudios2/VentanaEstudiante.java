package grupoestudios2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class VentanaEstudiante extends JFrame {

    private JLabel nombreLabel;
    private JLabel apellidoLabel;
    private JLabel estiloAprendizajeLabel;
    private JLabel fotoLabel;

    // Ruta de la imagen de perfil
    private static final String PATH_TO_IMAGE = "ruta/de/la/imagen.jpg";

    public VentanaEstudiante(String nombres, String apellidos, String estiloAprendizaje) {
        super("Ventana Estudiante");

        // Configurar la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        // Crear panel principal con BorderLayout
        JPanel panel = new JPanel(new BorderLayout());

        // Panel para los datos del estudiante
        JPanel datosPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        datosPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Etiquetas para mostrar los datos del estudiante
        nombreLabel = new JLabel("Nombre: " + nombres);
        apellidoLabel = new JLabel("Apellido: " + apellidos);
        estiloAprendizajeLabel = new JLabel("Estilo de Aprendizaje: " + estiloAprendizaje);

        // Cargar la foto de perfil
        fotoLabel = new JLabel();
        try {
            BufferedImage img = ImageIO.read(new File(PATH_TO_IMAGE));
            ImageIcon icon = new ImageIcon(img);
            fotoLabel.setIcon(icon);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Agregar etiquetas al panel de datos
        datosPanel.add(nombreLabel);
        datosPanel.add(apellidoLabel);
        datosPanel.add(estiloAprendizajeLabel);
        datosPanel.add(fotoLabel);

        // Panel para los botones
        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));

        // Botones
        JButton verEstudiantesButton = new JButton("Ver Estudiantes");
        JButton generarGruposButton = new JButton("Generar Grupos");

        // Estilo para los botones
        verEstudiantesButton.setPreferredSize(new Dimension(200, 50));
        generarGruposButton.setPreferredSize(new Dimension(200, 50));

        // Acciones de los botones
        verEstudiantesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AgenteVisualizacionEstudiantes agenteVisualizacionEstudiantes = new AgenteVisualizacionEstudiantes();
                agenteVisualizacionEstudiantes.obtenerEstudiantesPorEstilo(estiloAprendizaje);
               

            }
        });

        generarGruposButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Lógica para generar grupos de estudio
                JOptionPane.showMessageDialog(null, "Generar grupos de estudio");
            }
        });

        // Agregar botones al panel de botones
        botonesPanel.add(verEstudiantesButton);
        botonesPanel.add(generarGruposButton);

        // Agregar paneles al panel principal
        panel.add(datosPanel, BorderLayout.CENTER);
        panel.add(botonesPanel, BorderLayout.SOUTH);

        // Agregar panel principal a la ventana
        getContentPane().add(panel);
    }
}
