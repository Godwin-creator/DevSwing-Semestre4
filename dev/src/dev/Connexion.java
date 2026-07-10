package dev;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollBar;
import javax.swing.JTextField;

public class Connexion {

    public static void main(String[] args) {
            JFrame fenetre = new JFrame("Page de connexion");
            fenetre.setSize(300, 200);
            fenetre.setLocationRelativeTo(null);
            FlowLayout layout = new FlowLayout();
            fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel panneau = new JPanel();
            panneau.setLayout(layout);

//            JScrollBar bar = new JScrollBar();
            
            JLabel identifiant = new JLabel("Identifiant : ");
            JTextField champIdentifiant = new JTextField(15);
            
            JLabel password = new JLabel("Mot de passe : ");
            JPasswordField champPassword = new JPasswordField(15);
            
            JButton submit = new JButton("Se connecter");
            
//            JTree arbre = new JTree();
//            JCheckBox radio = new JCheckBox("En couple");
//            JTable table = new JTable(15, 20);
//            JTextArea zoneTexte = new JTextArea(20, 40);
//            JFormattedTextField texteFormate = new JFormattedTextField();
//            JDesktopPane paneBureau = new JDesktopPane();
//            JScrollPane scroll = new JScrollPane();

//            panneau.add(bar);
            panneau.add(identifiant);
            panneau.add(champIdentifiant);
            panneau.add(password);
            panneau.add(champPassword);
            panneau.add(submit);
//            panneau.add(arbre);
//            panneau.add(radio);
//            panneau.add(zoneTexte);
//            panneau.add(texteFormate);
//            panneau.add(table);
//            panneau.add(paneBureau);
//            panneau.add(scroll);

            fenetre.add(panneau);
            fenetre.setVisible(true);
    }
}


///
//////*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package dev;
//
//import javax.swing.JButton;
//import javax.swing.JFrame;
//import javax.swing.JLabel;
//import javax.swing.JPanel;
//import javax.swing.JTextField;
//
///**
// *
// * @author Godwin
// */
//public class Connexion {
//    public static void main(String[] args) {
//        JFrame fenetre = new JFrame("Page de connexion");
//        fenetre.setSize(350, 200);
//        fenetre.setLocationRelativeTo(null);
//        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//        
//        JPanel panneau = new JPanel();
//        
//        JLabel identifiant = new JLabel("Identifiant : ");
//        JTextField champIdentifiant = new JTextField("..........");
//        JLabel password = new JLabel("Mot de Passe : ");
//        JTextField champPassword = new JTextField("..........");
//        JButton submit = new JButton("Se connecter");
//        
//        panneau.add(identifiant);
//        panneau.add(champIdentifiant);
//        panneau.add(password);
//        panneau.add(champPassword);
//        panneau.add(submit);
//        
//        fenetre.add(panneau);
//        fenetre.setVisible(true);
//    }
//}


