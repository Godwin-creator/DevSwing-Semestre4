/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metier;

/**
 *
 * @author Godwin
 */
public class Niveau {
    private final String libelle;
    private final int nombreLignes;
    private final int nombreColonnes;
    private final int nombreMines;

    public Niveau() {
//        this.nombreLignes = 9;
//        this.nombreColonnes = 9;
//        this.nombreMines = 10;
         this("Débutant", 9, 9, 10);
    }

    public Niveau(String libelle, int nombreLignes, int nombreColones, int nombreMines) {
        this.libelle = libelle;
        this.nombreLignes = nombreLignes;
        this.nombreColonnes = nombreColones;
        this.nombreMines = nombreMines;
    }
    
    //Creation de cette methode pour faire le calcul du nbre de case une fois et l'appeller au besoin, sans toutefois faire le calcul 
    //à chaque moment
    public int getNombreCases(){
        return this.nombreLignes * this.nombreColonnes;
    }
    
    public String getLibelle(){
        return libelle;
    }

    public int getNombreLignes() {
        return nombreLignes;
    }

    public int getNombreColonnes() {
        return nombreColonnes;
    }

    public int getNombreMines() {
        return nombreMines;
    }

}
