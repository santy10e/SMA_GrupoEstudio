package grupoestudios2;

import jade.core.Agent;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;

import java.util.ArrayList;
import java.util.List;

public class AgenteMatchEstudiantes extends Agent {

    private List<String> estudiantesConEstilo;
    private List<String> grupo;

    protected void setup() {
        estudiantesConEstilo = new ArrayList<>();
        grupo = new ArrayList<>();
        addBehaviour(new MatchEstudiantesBehaviour());
    }

    private class MatchEstudiantesBehaviour extends jade.core.behaviours.CyclicBehaviour {
        public void action() {
            // Esperar mensaje solicitando estudiantes con el mismo estilo
            ACLMessage msg = receive(MessageTemplate.MatchPerformative(ACLMessage.REQUEST));
            if (msg != null) {
                String contenido = msg.getContent();
                if (contenido.startsWith("Estudiantes por estilo:")) {
                    // Obtener estilo de aprendizaje
                    String estilo = contenido.split(":")[1];
                    estudiantesConEstilo = obtenerEstudiantesPorEstilo(estilo);

                    // Enviar lista de estudiantes con el mismo estilo
                    ACLMessage respuesta = new ACLMessage(ACLMessage.INFORM);
                    respuesta.addReceiver(msg.getSender());
                    respuesta.setContent(String.join(",", estudiantesConEstilo));
                    send(respuesta);
                } else if (contenido.startsWith("Agregar estudiante:")) {
                    // Agregar estudiante al grupo
                    String estudiante = contenido.split(":")[1];
                    grupo.add(estudiante);
                } else if (contenido.equals("Finalizar grupo")) {
                    // Realizar acciones finales con el grupo, como almacenarlo o enviarlo a otro agente
                    System.out.println("Grupo finalizado:");
                    for (String estudiante : grupo) {
                        System.out.println("- " + estudiante);
                    }
                }
            } else {
                block();
            }
        }
    }

    // Método para simular obtener estudiantes por estilo de aprendizaje desde una base de datos o algún otro origen de datos
    private List<String> obtenerEstudiantesPorEstilo(String estilo) {
        List<String> estudiantes = new ArrayList<>();
        // Lógica para obtener estudiantes por estilo
        // Aquí puedes reemplazar este código con la lógica real para obtener estudiantes desde una base de datos o cualquier otro lugar
        estudiantes.add("Estudiante1 " + estilo);
        estudiantes.add("Estudiante2 " + estilo);
        estudiantes.add("Estudiante3 " + estilo);
        return estudiantes;
    }
}
