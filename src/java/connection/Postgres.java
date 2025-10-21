/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connection;
import java.sql.*;

/**
 *
 * @author PC
 */
public class Postgres {
    private Connection cone;
    public Postgres() throws SQLException,Exception{
        String URL = "jdbc:postgresql://localhost:5432/post?useUnicode=true&amp;characterEncoding=UTF-8";
        String USER = "postgres";
        String PASS= "sylvestre";
        Class.forName("org.postgresql.Driver");      
        this.cone = DriverManager.getConnection(URL, USER, PASS);
    }
    public Connection getConnection(){
        return cone;
    }
}
