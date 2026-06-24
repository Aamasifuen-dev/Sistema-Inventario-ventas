

package com.aplicaciones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author alexi
 */
public class Conexion {
    //Datos de la base de datos en MySQL 
     private static final String url = "jdbc:mysql://localhost:3306/sistema_ventas";
     private static final String user = "root";
     private static final String password = "123456";   
     
     
     public static Connection conectar (){
         Connection con = null;
         try{
             //permitimos la conexion 
             con = DriverManager.getConnection(url,user,password);
             System.out.println("¡Conexion Exitosa!");
         }catch(SQLException e){
             System.out.println("Error al conectar" + e.getMessage());
         }
           
         return con;
     
     
     }
    public static void main(String[] args) {
        Conexion c = new Conexion();
        c.conectar();
        
       
    }
}
