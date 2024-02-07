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

public class AgentePerfilEstudiantil extends Agent {

    protected void setup() {
        // Esperar un mensaje del AgenteRecursosAcademicos
        ACLMessage mensaje = blockingReceive();
        System.out.println("AgentePerfilEstudiantil recibió mensaje: " + mensaje.getContent());

        // Enviar un mensaje al AgenteConexion
        ACLMessage respuesta = new ACLMessage(ACLMessage.INFORM);
        respuesta.addReceiver(getAID("AgenteConexion"));
        respuesta.setContent("¡Hola AgenteConexion! Aquí está la información solicitada.");
        send(respuesta);
    }
}


