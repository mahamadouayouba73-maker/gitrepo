 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.scolaire;

/**
 *
 * @author AYOUBA
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class db {
    
    public static Connection mysconn(){
        
        Connection con = null;
        try{
            
            Class.forName("com.mysql.cj.jdbc.Driver"); //Chargement du Driver
            //Connectio a la base de donnée
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestion","root","");
            
            return con;
            
        } catch(ClassNotFoundException | SQLException e){
            System.out.println("Erreur de connexion:" + e.getMessage());
         }
        return null;
    }
    
}
