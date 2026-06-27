/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

/**
 *
 * @author Godwin
 */
public class EcouteurCaseUI extends MouseAdapter {

    @Override
    public void mouseClicked(MouseEvent e) {

        CaseUI caseUI = (CaseUI) e.getSource();

        if (SwingUtilities.isRightMouseButton(e)) {
//            System.out.println("Clic droit");
               caseUI.getCaseMetier().marquer();
               caseUI.afficher();
        }
        if (SwingUtilities.isLeftMouseButton(e)) {
//            System.out.println("Clic gauche");
               caseUI.getCaseMetier().devoiler();
               caseUI.getPlateau().afficher();
        }
        
        super.mouseClicked(e); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody

    }

}
