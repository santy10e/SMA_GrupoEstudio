package grupoestudios2;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

import javax.swing.*;

public class AgenteLogin extends Agent {

    protected void setup() {
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    if (msg.getContent().equals("Inicio de sesion")) {
                        String[] credenciales = msg.getContent().split(":"); // Formato: usuario:contraseña
                        String usuario = credenciales[0];
                        String contrasena = credenciales[1];
                        enviarCredenciales(usuario, contrasena);
                    }
                } else {
                    block();
                }
            }
        });
    }

    private void enviarCredenciales(String usuario, String contrasena) {
        ACLMessage mensajeAutenticacion = new ACLMessage(ACLMessage.REQUEST);
        mensajeAutenticacion.setContent(usuario + ":" + contrasena); // Enviamos usuario:contraseña
        mensajeAutenticacion.addReceiver(new AID("AgenteAutenticacion", AID.ISLOCALNAME)); // Nombre del agente de autenticación
        send(mensajeAutenticacion);

        // Esperar la respuesta del AgenteAutenticacion
        ACLMessage respuesta = blockingReceive();
        if (respuesta != null && respuesta.getContent().equals("true")) {
            // Si la respuesta es "true", el inicio de sesión fue exitoso
            JOptionPane.showMessageDialog(null, "Inicio de sesión exitoso", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            // Aquí puedes realizar otras acciones, como abrir una nueva ventana
        } else {
            // Si la respuesta es "false" o no se recibe ninguna respuesta, las credenciales son incorrectas
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
