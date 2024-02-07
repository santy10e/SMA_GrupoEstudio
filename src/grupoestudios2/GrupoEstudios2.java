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
        // Inicializar JADE
        Runtime rt = Runtime.instance();
        Profile p1 = new ProfileImpl();
        p1.setParameter(Profile.GUI, "true"); 
        AgentContainer mainContainer = rt.createMainContainer(p1);
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginGui().setVisible(true);
            }
        });


        try {
            // Crear el agente de autenticación
            AgentController agAuthController = mainContainer.createNewAgent("AgenteAutenticacion", "grupoestudios2.AgenteAutenticacion", null);
            agAuthController.start();

            // Crear el agente de login
            AgentController agenteLoginController = mainContainer.createNewAgent("AgenteLogin", "grupoestudios2.AgenteLogin", new Object[]{});
            agenteLoginController.start();

            // Pausa para evitar que el programa principal termine inmediatamente
            Thread.sleep(5000); // Puedes ajustar este tiempo según sea necesario
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}
