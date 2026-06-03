/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author yonat
 */
public class ConnectionDB {
    // URL de conexión a Neon con SSL habilitado
    private final String URL = "jdbc:postgresql://ep-crimson-firefly-app4b7fh.c-7.us-east-1.aws.neon.tech/neondb?sslmode=require";
    
    // Usuario y contraseña de Neon
    private final String USER = "neondb_owner";
    private final String PASSWORD = "npg_u0nCRT9GrBQs";
    
    public Connection getConnection(){
        try{
            Class.forName("org.postgresql.Driver");
            
            Connection conn = DriverManager.getConnection(
                    URL,
                    USER, 
                    PASSWORD 
            );
            
            System.out.println("Conexión Exitosa");
            return conn;
            
        } catch (Exception e){
            e.printStackTrace();
        }
        
        return null;
    }
    
    
}
