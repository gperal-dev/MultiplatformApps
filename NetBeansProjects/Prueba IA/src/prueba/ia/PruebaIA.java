/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba.ia;

import javax.swing.SwingUtilities;

/**
 *
 * @author luisj
 */
public class PruebaIA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
SwingUtilities.invokeLater(() -> {
            UserPreferences preferences = new UserPreferences();
            AIModel aiModel = new AIModel(preferences);
            new ColorChooserGUI(preferences, aiModel);
        });// TODO code application logic here
    }
    
}
