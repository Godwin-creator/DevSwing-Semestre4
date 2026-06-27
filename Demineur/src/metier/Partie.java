/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metier;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author Godwin
 */
public class Partie {

    private LocalDate heureDebut;
    private LocalDate heureFin;
    private boolean gagnee = false;

    private List<Case> cases = new ArrayList();
    private Minuteur minuteur;
    private CompteurMine compteMine;
    private Niveau niveau;
    private EtatJeuEnum etat;

    public Partie(Niveau niveau) {
        this.niveau = niveau;
        this.etat = EtatJeuEnum.ATTENTE;
        int nombreCases = niveau.getNombreCases();
        for (int i = 0; i < nombreCases; i++) {
            // "case" est un mot résérvé du langage et donc on ajoute "_" au debut pour le garder
            Case _case = new Case(this);
            this.cases.add(_case);
        }
    }
    
    public void demarrer(Case premiereCase){
        if(this.etat == EtatJeuEnum.ATTENTE){
            this.etat = EtatJeuEnum.ENCOURS;
            this.setMines(premiereCase);
        }
    }

    
    public void setMines(Case caseExceptee){
        int nombreMines = this.niveau.getNombreMines();
        int nombreCases = this.niveau.getNombreCases();
        int compteur = 0;
        Random random = new Random();
        while(compteur < nombreMines){
            int position = random.nextInt(nombreCases);
            Case _case = this.cases.get(position);
            if(!_case.isMinee() && _case != caseExceptee){
                _case.setMine();
                compteur ++;
            }
        }
    }
    
    public Case getCase(int ligne, int colonne) throws Exception {
        int nombreColonnes = this.niveau.getNombreColonnes();
        int position = ligne * nombreColonnes + colonne;
        if (position < 0 || position >= this.niveau.getNombreCases()) {
            throw new Exception("Coordonnées invalides");
        }
        return this.cases.get(position);
    }
    
    public void terminerAvecEchec(){
        this.etat = EtatJeuEnum.TERMINER;
        this.toutDevoiler();
    }
    
    public void terminerAvecVictoire(){
        
    }
    
    public void toutDevoiler(){
        for (Case _case : cases) {
            _case.devoiler();
        }
    }

    public LocalDate getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalDate heureDebut) {
        this.heureDebut = heureDebut;
    }

    public LocalDate getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalDate heureFin) {
        this.heureFin = heureFin;
    }

    public boolean isGagnee() {
        return gagnee;
    }

    public void setGagnee(boolean gagnee) {
        this.gagnee = gagnee;
    }

    public List<Case> getCases() {
        return cases;
    }

    public void setCases(List<Case> cases) {
        this.cases = cases;
    }

    public Minuteur getMinuteur() {
        return minuteur;
    }

    public void setMinuteur(Minuteur minuteur) {
        this.minuteur = minuteur;
    }

    public CompteurMine getCompteMine() {
        return compteMine;
    }

    public void setCompteMine(CompteurMine compteMine) {
        this.compteMine = compteMine;
    }

    public Niveau getNiveau() {
        return niveau;
    }

    public void setNiveau(Niveau niveau) {
        this.niveau = niveau;
    }

}
