package grupoestudios2;

import jade.core.AID;
import jade.core.Agent;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EstudianteSelectorAgent extends Agent {

    protected void setup() {
        addBehaviour(new EstudianteSelectorBehaviour());
    }

    private class EstudianteSelectorBehaviour extends jade.core.behaviours.CyclicBehaviour {

        public void action() {
            ACLMessage msg = receive(MessageTemplate.MatchPerformative(ACLMessage.REQUEST));
            if (msg != null) {
                String contenido = msg.getContent();
                if (contenido.startsWith("Seleccionar compañeros de grupo con estilo:")) {
                    String estilo = contenido.split(":")[1];
                    String usuarioLogeado = contenido.split(":")[2];
                    List<Estudiante> estudiantes = obtenerEstudiantesPorEstilo(estilo);
                    enviarListaEstudiantes(estudiantes, msg.getSender());
                }
            } else {
                block();
            }
        }

        private List<Estudiante> obtenerEstudiantesPorEstilo(String estilo) {
            List<Estudiante> estudiantes = new ArrayList<>();
            String url = "jdbc:mysql://localhost:3306/sma_grupo";
            String user = "root";
            String password = "";

            try (Connection connection = DriverManager.getConnection(url, user, password)) {
                String query = "SELECT nombres, apellidos, estilo_aprendizaje, carrera, ciclo FROM estudiantes WHERE estilo_aprendizaje = ?";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, estilo);
                    try (ResultSet resultSet = statement.executeQuery()) {
                        while (resultSet.next()) {
                            String nombre = resultSet.getString("nombres");
                            String apellido = resultSet.getString("apellidos");
                            String estiloAprendizaje = resultSet.getString("estilo_aprendizaje");
                            String carrera = resultSet.getString("carrera");
                            String ciclo = resultSet.getString("ciclo");
                            estudiantes.add(new Estudiante(nombre, apellido, estiloAprendizaje, carrera, ciclo));
                        }
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return estudiantes;
        }

        private void enviarListaEstudiantes(List<Estudiante> estudiantes, AID receiver) {
            ACLMessage respuesta = new ACLMessage(ACLMessage.INFORM);
            respuesta.addReceiver(receiver);
            StringBuilder contenido = new StringBuilder();
            contenido.append("Seleccione sus compañeros de grupo:\n");
            for (int i = 0; i < estudiantes.size(); i++) {
                contenido.append(i + 1).append(". ").append(estudiantes.get(i).getNombre()).append(" ")
                        .append(estudiantes.get(i).getApellido()).append("\n");
            }
            respuesta.setContent(contenido.toString());
            send(respuesta);
        }
    }
}
