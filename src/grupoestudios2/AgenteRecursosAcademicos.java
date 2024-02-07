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

public class AgenteRecursosAcademicos extends Agent {

    protected void setup() {
        // Esperar un mensaje del AgenteConexion
        ACLMessage mensaje = blockingReceive();
        System.out.println("AgenteRecursosAcademicos recibió mensaje: " + mensaje.getContent());

        // Enviar un mensaje al AgentePerfilEstudiantil
        ACLMessage respuesta = new ACLMessage(ACLMessage.INFORM);
        respuesta.addReceiver(getAID("AgentePerfilEstudiantil"));
        respuesta.setContent("¡Hola AgentePerfilEstudiantil! Aquí tienes algunos recursos académicos.");
        send(respuesta);
    }
}

