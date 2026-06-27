/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import metier.Case;
import metier.Partie;

/**
 *
 * @author Godwin
 */
public class Plateau extends JFrame {

    private Partie partie;
    private JPanel champ = new JPanel();
    private List<CaseUI> casesUIs = new ArrayList();
    private JPanel header = new JPanel();

    public Plateau(Partie partie) {
        this.partie = partie;
        this.setSize(500, 500);
        this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.initialiserChamp();
        this.add(champ, BorderLayout.CENTER);
        this.restart();
    }
    
    public void afficher() {
        for (CaseUI casesUI : casesUIs) {
            casesUI.afficher();
        }
    }
    
    public void restart(){
        JButton buttonRestart = new JButton("Restart");
        this.add(header, BorderLayout.NORTH);
        header.add(buttonRestart);
    }

    private void initialiserChamp() {
        int nombreLignes = this.partie.getNiveau().getNombreLignes();
        int nombreColonnes = this.partie.getNiveau().getNombreColonnes();
        champ.setLayout(new GridLayout(nombreLignes, nombreColonnes));
        
        for (Case _case : this.partie.getCases()) {
            CaseUI caseUI = new CaseUI(_case, this);
            this.champ.add(caseUI);
            this.casesUIs.add(caseUI);
        }
    }
    
    public List<CaseUI> getCaseUIs(){
        return casesUIs;
    }
}
