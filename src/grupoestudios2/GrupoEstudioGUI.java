package grupoestudios2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class GrupoEstudioGUI extends JFrame {

    private JTable estudiantesTable;
    private JButton salirButton;
    private JTextArea chatTextArea;
    private JTextField mensajeTextField;
    private JButton enviarButton;
    private JButton salirVentanaButton;

    public GrupoEstudioGUI(List<Estudiante> estudiantes, Estudiante usuarioLogeado) {
        setTitle("Seleccionar compañeros de grupo");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Panel para la tabla de estudiantes
        JPanel tablePanel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Nombre");
        model.addColumn("Apellido");
        agregarFilas(model, estudiantes);
        estudiantesTable = new JTable(model);
        tablePanel.add(new JScrollPane(estudiantesTable), BorderLayout.CENTER);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // Panel para el chat
        JPanel chatPanel = new JPanel(new BorderLayout());
        chatTextArea = new JTextArea();
        chatTextArea.setEditable(false);
        JScrollPane chatScrollPane = new JScrollPane(chatTextArea);
        chatPanel.add(chatScrollPane, BorderLayout.CENTER);
        mainPanel.add(chatPanel, BorderLayout.EAST);

        // Panel para el botón de enviar y salir de la ventana
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1));
        JPanel sendPanel = new JPanel(new FlowLayout());
        mensajeTextField = new JTextField(20);
        sendPanel.add(mensajeTextField);
        enviarButton = new JButton("Enviar");
        enviarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String mensaje = mensajeTextField.getText();
                if (!mensaje.isEmpty()) {
                    agregarMensajeChat(usuarioLogeado.getNombre() + ": " + mensaje);
                    mensajeTextField.setText("");
                }
            }
        });
        sendPanel.add(enviarButton);
        buttonPanel.add(sendPanel);

        // Botón para salir de la ventana
        salirVentanaButton = new JButton("Salir de la ventana");
        salirVentanaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        buttonPanel.add(salirVentanaButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        getContentPane().add(mainPanel);
    }

    private void agregarFilas(DefaultTableModel model, List<Estudiante> estudiantes) {
        for (Estudiante estudiante : estudiantes) {
            model.addRow(new Object[]{estudiante.getNombre(), estudiante.getApellido()});
        }
    }

    public void agregarMensajeChat(String mensaje) {
        chatTextArea.append(mensaje + "\n");
    }
}
