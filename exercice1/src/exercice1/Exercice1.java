/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercice1;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Godwin
 */
public class Exercice1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        JFrame fenetre = new JFrame("Exercice 1");
        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fenetre.setSize(800, 500);
        fenetre.setLocationRelativeTo(null);

        JPanel panelSud = new JPanel();
        JPanel panelNord = new JPanel();
        JPanel panelOuest = new JPanel();
        JPanel panelCentre = new JPanel();

        panelSud.setBackground(Color.gray);
        panelNord.setBackground(Color.green);
        panelOuest.setBackground(Color.black);
        panelCentre.setBackground(Color.white);

        BorderLayout placement = new BorderLayout();
        fenetre.setLayout(placement);

        JLabel LabelNord = new JLabel("connecté: username");
        JLabel LabelCentre = new JLabel("Titre de page 1");
        JLabel LabelOuest = new JLabel("Menu");
        JLabel LabelSud = new JLabel("&copy Copyright ...");

        panelSud.add(LabelSud);
        panelNord.add(LabelNord);
        panelOuest.add(LabelOuest);
        panelCentre.add(LabelCentre);

        fenetre.add(panelCentre, BorderLayout.CENTER);
        fenetre.add(panelSud, BorderLayout.SOUTH);
        fenetre.add(panelOuest, BorderLayout.WEST);
        fenetre.add(panelNord, BorderLayout.NORTH);

        fenetre.setVisible(true);
    }

}
