/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 *
 * @author Godwin
 */
public class MaFenetre {

    public static void main(String[] args) {
        // Toujours créer l'UI dans le thread dédié (EDT)
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Ma première fenêtre");
            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // centrer à l'écran
            frame.setVisible(true);
        });

        JFrame frame = new JFrame("Formulaire");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

// Créer un panneau
        JPanel panel = new JPanel();

// Créer les composants
        JLabel label = new JLabel("Nom :");
        JTextField champ = new JTextField(20); // 20 colonnes de large
        JButton bouton = new JButton("Valider");

// Ajouter au panneau
        panel.add(label);
        panel.add(champ);
        panel.add(bouton);

// Ajouter le panneau à la fenêtre
        frame.add(panel);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
