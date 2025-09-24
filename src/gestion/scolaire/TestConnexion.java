/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.scolaire;

import java.sql.Connection;

/**
 *
 * @author AYOUBA
 */
public class TestConnexion {
    
    public static void main(String[] args){
    
    Connection conn = db.mysconn(); // appelé la methode de connexion
    
    // verifier la connexion
    if(conn != null){
        System.out.println("Test reussi : Connexion bien etablie");
    }else {
         System.out.println("Test echoue : Connexion non etablie");
        }
    }
    
}
