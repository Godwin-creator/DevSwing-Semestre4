/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test.jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Godwin
 */
  

    public class TestJdbc2 {

        /**
         * @param args the command line arguments
         */
        public static void main(String[] args) {
            // TODO code application logic here
            getConnection();
        }

        private static Connection getConnection() {
            String url = "jdbc:postgresql://localhost:5432/testjdbc";
            String login = "postgres";
            String motDePasse = "2006FORGIVE";

            try {
                Connection connexion = DriverManager.getConnection(url, login, motDePasse);
                System.out.println("Connexion etablie avec la base de donnee 'testjdbc'");
                return connexion;
            } catch (Exception e) {
                return null;
            }
        }

    }

