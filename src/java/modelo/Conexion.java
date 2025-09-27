/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author crisf
 */
public class Conexion {
    public Connection conexionBD;
    private final String puerto = "3306";
    private final String db = "db_empresa";
    private final String urlConexion = String.format("jdbc:mysql://localhost:%s/%s?serverTimezone=UTC",puerto,db);
    private final String usuario = "root";
    private final String contra = "01346795";
    private final String jbc = "com.mysql.cj.jdbc.Driver";
    
    public void abrir_conexion(){
     try{
         Class.forName(jbc);
         conexionBD = DriverManager.getConnection(urlConexion,usuario,contra);
         System.out.println("Conexion Exitosa...");
     }catch(ClassNotFoundException | SQLException ex){
        System.out.println("Error" + ex.getMessage());
    }
    }
    
    public void cerrar_conexion(){
        try{
            conexionBD.close();
        }catch (SQLException ex){
            System.out.println("Error"+ ex.getMessage());
        }
    }
}
