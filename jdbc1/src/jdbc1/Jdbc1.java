/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jdbc1;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

/**
 *
 * @author Godwin
 */
public class Jdbc1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        getConnection();
        //ajouter();
        //trouver();
        //connexionUtilisateurV2();
    }
    
    private static void connexionUtilisateurV2(){
        String login = "user1";
        String motDePasse = "123123";
        
        //Avec une injection sql, on peut avoir une connexion etablie vu que '1' = '1'
        //String motDePasse = "1' or '1' = '1";
        
        Connection connexion = getConnection();
        
        //String sql = "SELECT * FROM utilisateurs WHERE identifiant = '"+login+"'"+"AND mot_de_passe = '" + motDePasse + "';";
        String sql = "SELECT * FROM utilisateurs WHERE identifiant =  ? "+"AND mot_de_passe = ?;";
        try {
            PreparedStatement etat = connexion.prepareStatement(sql);
            
            etat.setString(1, login);
            etat.setString(2, motDePasse);
            
            java.sql.ResultSet resultat = etat.executeQuery();
            if(resultat.next()){
                System.out.println("Connexion etablie avec succes");
            } else {
                System.out.println("Identifiant ou mot de passe incorrect");
            }
            etat.close();
            connexion.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
        private static void connexionUtilisateurV3(){
         Utilisateur utilisateur = new Utilisateur("user1", "123123");
        String login = "user1";
        String motDePasse = "123123";
        
        //Avec une injection sql, on peut avoir une connexion etablie vu que '1' = '1'
        //String motDePasse = "1' or '1' = '1";
        
        Connection connexion = getConnection();
        
        //String sql = "SELECT * FROM utilisateurs WHERE identifiant = '"+login+"'"+"AND mot_de_passe = '" + motDePasse + "';";
        String sql = "SELECT * FROM utilisateurs WHERE identifiant =  ? "+"AND mot_de_passe = ?;";
        try {
            PreparedStatement etat = connexion.prepareStatement(sql);
            
            etat.setString(1, utilisateur.getIdentifiant());
            etat.setString(2, utilisateur.getMotDePasse());
            
            java.sql.ResultSet resultat = etat.executeQuery();
            if(resultat.next()){
                System.out.println("Connexion etablie avec succes");
            } else {
                System.out.println("Identifiant ou mot de passe incorrect");
            }
            etat.close();
            connexion.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
        
    private static void trouver(){
        Connection connexion = getConnection();
        
        String sql = "SELECT * FROM utilisateurs WHERE id = '1';";
        try {
            Statement etat = connexion.createStatement();
            java.sql.ResultSet resultat = etat.executeQuery(sql);
            if(resultat.next()){
                System.out.println("id = " + resultat.getString(1));;
                System.out.println("identifiant = " + resultat.getString(2));;
                //System.out.println("Mot de passe = " + resultat.getString(3));;
            }
            etat.close();
            connexion.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    
    private static void ajouter(){
        Connection connexion = getConnection();
        String sql = "INSERT INTO utilisateurs(identifiant, mot_de_passe)"
                    + "VALUES ('user4', '123123');";
        try {
            Statement etat = connexion.createStatement();
            etat.execute(sql);
            etat.close();
            connexion.close();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }
    
    private static Connection getConnection(){
        String url = "jdbc:postgresql://localhost:5432/jdbc";
        String login = "jdbc" ;
        String motDePasse = "2006FORGIVE";
        try {
            Connection connexion = DriverManager.getConnection(url, login, motDePasse);
            System.out.println("Connexion etablie avec succes !");
            return connexion;
        } catch (Exception e) {
            //System.out.println("Connexion échouée !");
            return null;
        }
    }
            
    
}
