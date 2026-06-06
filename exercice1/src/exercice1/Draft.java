/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercice1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 *
 * @author Godwin
 */

public class Draft {
    public static void main(String[] args) {
            JFrame fenetre = new JFrame("Exercice 1");
            fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            fenetre.setSize(800, 500);
            fenetre.setLocationRelativeTo(null);
            fenetre.setLayout(new BorderLayout());

            JPanel panelNord = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            panelNord.setBackground(new Color(31, 56, 100));
            JLabel labelNord = new JLabel("Connecté : username");
            labelNord.setForeground(Color.WHITE);
            panelNord.add(labelNord);

            JPanel panelOuest = new JPanel();
            panelOuest.setLayout(new BoxLayout(panelOuest, BoxLayout.Y_AXIS));
            panelOuest.setBackground(new Color(220, 220, 220));
            panelOuest.setPreferredSize(new Dimension(150, 0)); // largeur fixe
            for (String texte : new String[]{"Menu", "Page 1", "Page 2", "Page 3", "Page 4", "Page 5"}) {
                JLabel lbl = new JLabel(texte);
                lbl.setBorder(BorderFactory.createEmptyBorder(5, 10, 2, 0)); // petite marge
                panelOuest.add(lbl);
            }

            JPanel panelCentre = new JPanel(new FlowLayout(FlowLayout.LEFT));
            panelCentre.setBackground(new Color(240, 240, 240));
            panelCentre.add(new JLabel("Titre de page 1"));

            JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
            panelSud.setBackground(new Color(100, 130, 180));
            JLabel labelSud = new JLabel("© Copyright ...");
            labelSud.setForeground(Color.WHITE);
            panelSud.add(labelSud);

            fenetre.add(panelNord, BorderLayout.NORTH);
            fenetre.add(panelOuest, BorderLayout.WEST);
            fenetre.add(panelCentre, BorderLayout.CENTER);
            fenetre.add(panelSud, BorderLayout.SOUTH);

            fenetre.setVisible(true);
    }
}