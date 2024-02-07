/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grupoestudios2;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;

/**
 *
 * @author santiagotene
 */
public class GrupoEstudios2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Inicializar la plataforma JADE con Sniffer
        Runtime rt = Runtime.instance();
        Profile p = new ProfileImpl();
        p.setParameter(Profile.GUI, "true");  // Habilitar interfaz gráfica
        AgentContainer container = rt.createMainContainer(p);

        try {
            // Iniciar AgenteConexion
            AgentController agenteConexionController = container.createNewAgent(
                    "AgenteConexion", AgenteConexion.class.getName(), new Object[0]);
            agenteConexionController.start();

            // Iniciar AgenteRecursosAcademicos
            AgentController agenteRecursosAcademicosController = container.createNewAgent(
                    "AgenteRecursosAcademicos", AgenteRecursosAcademicos.class.getName(), new Object[0]);
            agenteRecursosAcademicosController.start();
            
            // Iniciar el Agente de Perfil Estudiantil
            AgentController agentePerfilController = container.createNewAgent(
                "AgentePerfilEstudiantil", AgentePerfilEstudiantil.class.getName(), null);
            agentePerfilController.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
