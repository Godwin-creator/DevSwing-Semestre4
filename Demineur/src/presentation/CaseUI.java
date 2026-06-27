/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation;

import java.awt.Color;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import metier.Case;

/**
 *
 * @author Godwin
 */
public class CaseUI extends JButton{
    
    private final Case caseMetier;
    private final Plateau plateau;
    
    public CaseUI(Case caseMetier, Plateau plateau){
        this.plateau = plateau;
        this.caseMetier = caseMetier;
        EcouteurCaseUI ecouteur = new EcouteurCaseUI();
        this.addMouseListener(ecouteur);
        this.afficher();
    }
    
    
    public void afficher(){
        if(this.caseMetier.isDevoilee()){
            if (this.caseMetier.isMinee()) {
                this.afficherMine();
            } else {
                this.afficherContenu();
            }
        } else if (this.caseMetier.isMarquee()) {
            this.afficherDrapeau();
        } else {
            this.setIcon(null);
        }
    }
    
    public void afficherContenu(){
        this.setBackground(Color.LIGHT_GRAY);
        String texte = this.caseMetier.getContenu();
        this.setText(texte);
    }
    
    public  void afficherDrapeau(){
        URL url = getClass().getResource("/images/drapeau.png");
        ImageIcon icone = new ImageIcon(url);
        this.setIcon(icone);
    }
    
    public Case getCaseMetier(){
        return this.caseMetier;
    }
    
    public void rafraichir(){
        URL url = getClass().getResource("/images/drapeau.png");
        ImageIcon icone = new ImageIcon(url);
        this.setIcon(icone);
    }
    
    private void afficherMine(){
        URL url = getClass().getResource("/images/mine.png");
        ImageIcon icone = new ImageIcon(url);
        this.setIcon(icone);
    }
    
    public Plateau getPlateau(){
        return plateau;
    }
}
