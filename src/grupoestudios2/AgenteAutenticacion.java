package grupoestudios2;

import jade.lang.acl.ACLMessage;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AgenteAutenticacion extends Agent {

    protected void setup() {
        String nombreAgente = getLocalName();
        System.out.println("El nombre de mi agente es: " + nombreAgente);

        //AgenteLogin miLogin = new AgenteLogin(this);
        //miLogin.setVisible(true);
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    if (msg.getContent().equals("Inicio de sesion")) {
                        String[] credenciales = msg.getContent().split(":"); // Formato: usuario:contraseña
                        String usuario = credenciales[0];
                        String contrasena = credenciales[1];
                        boolean autenticado = autenticarUsuario(usuario, contrasena);
                        ACLMessage respuesta = new ACLMessage(ACLMessage.INFORM);
                        respuesta.addReceiver(msg.getSender());
                        respuesta.setContent(Boolean.toString(autenticado));
                        send(respuesta);
                    }
                } else {
                    block();
                }
            }
        });
    }

    private boolean autenticarUsuario(String usuario, String contrasena) {
        // Se asume que tienes una tabla llamada "usuarios" en tu base de datos con campos "usuario" y "contrasena"
        String url = "jdbc:mysql://localhost:3306/sma_grupo";
        String user = "root";
        String password = "";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT * FROM usuarios WHERE usuario = ? AND contrasena = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, usuario);
                statement.setString(2, contrasena);
                try (ResultSet resultSet = statement.executeQuery()) {
                    return resultSet.next(); // Si hay algún resultado, significa que las credenciales son válidas
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Si hay algún error de SQL, consideramos que la autenticación falla
        }
    }
}
