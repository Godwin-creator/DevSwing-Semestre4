/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package demineur;

import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;
import metier.Niveau;
import metier.Partie;
import presentation.Plateau;

/**
 *
 * @author Godwin
 */
public class Demineur {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws UnsupportedLookAndFeelException {
        // TODO code application logic here
        UIManager.setLookAndFeel(new NimbusLookAndFeel());
        fairePartie();
    }

    private static void fairePartie() {
        Niveau niveau = new Niveau();
        Partie partie = new Partie(niveau);
        Plateau plateau = new Plateau(partie);
        plateau.setVisible(true);
    }

}
