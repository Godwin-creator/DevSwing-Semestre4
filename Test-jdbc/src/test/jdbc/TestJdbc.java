package test.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestJdbc{
        public static void main(String[] args) {
            getConnection();
        }
    
    private static Connection getConnection(){
        String url = "jdbc:postgresql::localhost:5432/testjdbc";
        String login = "postgres";
        String motDePasse = "2006FORGIVE";
        
        try {
            Connection connexion = DriverManager.getConnection(url, login, motDePasse);
            System.out.println("Connexion etablie avec la base de donnee");
            return connexion;
        } catch (Exception e) {
            return null;
        }
    }
}