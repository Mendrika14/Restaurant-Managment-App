/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import connection.Postgres;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Vector;

/**
 *
 * @author MON PC
 */
public class AchatDao {
    public static Vector<Achat> get_achat(Connection con)throws SQLException,Exception{
        Vector<Achat> liste=null;
        PreparedStatement stmt=null;
       ResultSet fin=null;
        try{
        
            String dona="SELECT *from v_facture";
            stmt=con.prepareStatement(dona);            
            fin=stmt.executeQuery();
            liste=new Vector<Achat>();
            int iaa=0;
            while(fin.next()){
                liste.add(new Achat(fin.getString(1),fin.getString(2),fin.getString(3),fin.getInt(4),fin.getObject(5).toString(),fin.getInt(6)));
            }
        }
        finally{
            if(stmt!=null){
             stmt.close(); 
            }
            if(fin!=null){
             fin.close(); 
            }
        }
        System.out.println("TTTTTT   "+liste);
        return liste;
    }
    public static Vector<Achat> liste_vente(Connection con)throws SQLException,Exception{
        Vector<Achat> liste=null;
        PreparedStatement stmt=null;
        try{
            String dona="SELECT *from v_vola";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            liste=new Vector<Achat>();
            int iaa=0;
            while(fin.next()){
                liste.add(new Achat(fin.getString(5),fin.getString(1),fin.getInt(2),fin.getObject(3).toString(),fin.getInt(4)));
            }
        }
        finally{
            if(con!=null){
             con.close(); 
            }
        }
        return liste;
    }    
    
    public static LocalDate get_last_achat(String idCLient,Connection con)throws SQLException,Exception{
        LocalDate liste=null;
        PreparedStatement stmt=null;
        ResultSet fin=null;
        try{
            String dona="SELECT *from Achat_valide";
            stmt=con.prepareStatement(dona);            
             fin=stmt.executeQuery();
            int iaa=0;
            while(fin.next()){
                if(fin.getString(1).compareTo(idCLient)==0){
                    String[] plis=fin.getString(2).split(" ");
                    liste=LocalDate.parse(plis[0]);
                }
            }
        }
        finally{
            if(stmt!=null){
             stmt.close(); 
            }
            if(fin!=null){
             fin.close(); 
            }
        }

        return liste;
    }
    public static void save(Achat pro,Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            String dona="SELECT nextval('achatseq')";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            int iaa=0;
            while(fin.next()){
                iaa=fin.getInt(1);
            }
            String inserer="";
            String don="Insert into Achat values('ACH"+iaa+"','"+pro.getClient()+"','"+pro.getProduit()+"','"+LocalDate.now().toString()+"',"+pro.getQuantite()+")";
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
            if(stmt!=null){
             stmt.close();            
            }
        }
    }
    public static void commander(String id,Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            String inserer="";
            String don="Insert into Achat_valide values('"+id+"','"+LocalDate.now().toString()+"')";
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
            if(stmt!=null){
                stmt.close();            
            }
        }
    }
    public static void delete(String pro,Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            String don="delete from Achat where idAchat like '"+pro+"'";            
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
             con.close();            
        }
    }
}
