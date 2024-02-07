/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grupoestudios2;

/**
 *
 * @author santiagotene
 */

import jade.core.Agent;
import jade.lang.acl.ACLMessage;

public class AgenteConexion extends Agent {

    protected void setup() {
        // Enviar un mensaje al AgenteRecursosAcademicos
        ACLMessage mensaje = new ACLMessage(ACLMessage.INFORM);
        mensaje.addReceiver(getAID("AgenteRecursosAcademicos"));
        mensaje.setContent("¡Hola AgenteRecursosAcademicos! ¿Puedes proporcionar recursos académicos?");
        send(mensaje);

        // Esperar una respuesta del AgenteRecursosAcademicos
        ACLMessage respuesta = blockingReceive();
        System.out.println("AgenteConexion recibió respuesta: " + respuesta.getContent());
    }
}



