package grupoestudios2;

import jade.core.AID;
import jade.lang.acl.ACLMessage;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginGui extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    public LoginGui() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Login");

        JPanel panel = new JPanel();
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        JLabel lblUsuario = new JLabel("Usuario:");
        txtUsuario = new JTextField(20);
        JLabel lblContrasena = new JLabel("Contraseña:");
        txtContrasena = new JPasswordField(20);

        JButton btnIniciarSesion = new JButton("Iniciar Sesión");
        btnIniciarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });

        GroupLayout.SequentialGroup hGroup = layout.createSequentialGroup();
        hGroup.addGroup(layout.createParallelGroup()
                .addComponent(lblUsuario)
                .addComponent(lblContrasena)
                .addComponent(btnIniciarSesion)
        );
        hGroup.addGroup(layout.createParallelGroup()
                .addComponent(txtUsuario)
                .addComponent(txtContrasena)
        );
        layout.setHorizontalGroup(hGroup);

        GroupLayout.SequentialGroup vGroup = layout.createSequentialGroup();
        vGroup.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(lblUsuario)
                .addComponent(txtUsuario)
        );
        vGroup.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(lblContrasena)
                .addComponent(txtContrasena)
        );
        vGroup.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(btnIniciarSesion)
        );
        layout.setVerticalGroup(vGroup);

        add(panel);

        pack();
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText();
        String contrasena = new String(txtContrasena.getPassword());

        // Crear un mensaje para enviar al agente de login
        ACLMessage mensaje = new ACLMessage(ACLMessage.REQUEST);
        mensaje.setContent(usuario + ":" + contrasena);
        mensaje.addReceiver(new AID("AgenteLogin", AID.ISLOCALNAME)); // Nombre del agente de login
        LoginGui.this.dispose(); // Cerrar la ventana de inicio de sesión GUI

        // Enviar el mensaje al agente de login
        AgenteLogin agenteLogin = new AgenteLogin();
        agenteLogin.send(mensaje);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginGui().setVisible(true);
            }
        });
    }
}
