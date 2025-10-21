/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import connection.Postgres;
import java.sql.*;
import java.time.LocalDate;
import java.util.Vector;


/**
 *
 * @author PC
 */
public class ClientDao {
    public static void save(Client pro,Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            String dona="SELECT nextval('cliseq')";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            int iaa=0;
            while(fin.next()){
                iaa=fin.getInt(1);
            }
            String inserer="";
            String don="Insert into Client values('CLI"+iaa+"','"+pro.getEmail()+"','"+pro.getMdp()+"','"+pro.getNom()+"','"+pro.getPrenom()+"',"+pro.getAge()+",'"+pro.getAdresse()+"','"+pro.getSexe()+"')";
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
            if(con!=null){
             con.close();            
            }
        }
    }
    public static Vector<Client> get_client(Connection con)throws SQLException,Exception{
        Vector<Client> liste=null;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from Client";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            liste=new Vector<Client>();
            int iaa=0;
            while(fin.next()){
                liste.add(new Client(fin.getString(1),fin.getString(2),fin.getString(3),fin.getString(4),fin.getString(5),fin.getInt(6),fin.getString(7),fin.getString(8)));
            }
        }
        finally{
            if(con!=null){
             con.close(); 
            }
        }
        return liste;
    }
    public static void valide(String id,Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            String don="Insert into Achat_valide values('"+id+"',"+LocalDate.now().toString()+")";            
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
             con.close();            
        }
    }
}
