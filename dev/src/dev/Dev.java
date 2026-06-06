/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dev;

import java.awt.Cursor;
import javax.swing.JFrame;

/**
 *
 * @author Godwin
 */
public class Dev {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CreerWindows();
    }
    
    public static void CreerWindows(){
        JFrame windows = new JFrame("Swing windows");
        windows.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        windows.setSize(500, 500);
        //cette approche implique que je dois calculer les dimenssion à chaque fois
                //windows.setLocation(800, 100);
        // Ici je peux mettre 'null' ou 'windows'
                windows.setLocationRelativeTo(null);
        //Cette approche est obsolète
            //windows.setCursor(Cursor.WAIT_CURSOR); 
        windows.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        windows.setVisible(true);
    }
}
