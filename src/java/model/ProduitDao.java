/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import connection.Postgres;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

/**
 *
 * @author PC
 */
public class ProduitDao {
    public static Vector<Produit> get_produit(Connection con) throws SQLException,Exception{
        Statement stmt=null;
        Vector<Produit> ve=null;
        try{
            String sql="select * from Produit";
            System.out.println(sql);
            stmt=con.createStatement();
            ResultSet fin=stmt.executeQuery(sql);
            if(fin!=null){
                ve=new Vector<Produit>();
                while(fin.next()){
                    ve.add(new Produit(fin.getString(1),fin.getString(2),fin.getString(3),fin.getDouble(4),fin.getString(5),0));
                }                
            }
        }
        finally{
            if(con!=null){
                con.close();
            }
            if(stmt!=null){
                stmt.close();
            }
        }
        return ve;
    }
    public static Vector<Produit> get_menu(String id,Connection con) throws SQLException,Exception{
        Statement stmt=null;
        Vector<Produit> ve=null;
        try{
            String sql="select * from v_menu";
            if(id!=null){
                sql+=" where idProduit like '"+id+"'";
            }
            System.out.println(sql);
            stmt=con.createStatement();
            ResultSet fin=stmt.executeQuery(sql);
            if(fin!=null){
                ve=new Vector<Produit>();
                while(fin.next()){
//                    ve.add(new Produit(fin.getString(1),fin.getString(2),fin.getString(3),fin.getDouble(4),fin.getString(5)));
                 ve.add(new Produit(fin.getString(1),fin.getString(2),fin.getString(3),fin.getDouble(4),fin.getString(5),fin.getInt(6)));

                }                
            }
        }
        finally{
            if(stmt!=null){
                stmt.close();
            }
        }
        return ve;
    }
    public static Vector<Produit> get_favori(Connection con) throws SQLException,Exception{
        Statement stmt=null;
        Vector<Produit> ve=null;
        try{
            String sql="select * from v_favori";
            System.out.println(sql);
            stmt=con.createStatement();
            ResultSet fin=stmt.executeQuery(sql);
            if(fin!=null){
                ve=new Vector<Produit>();
                while(fin.next()){
                    ve.add(new Produit(fin.getString(1),fin.getString(2),fin.getString(3),fin.getDouble(4),fin.getString(5),0));
                }                
            }
        }
        finally{
            if(con!=null){
                con.close();
            }
            if(stmt!=null){
                stmt.close();
            }
        }
        return ve;
    }
    public static Produit find_produit(String id,Connection con) throws SQLException,Exception{
        Statement stmt=null;
        Produit ve=null;
         ResultSet fin=null;
        try{
            String sql="select * from produit where idProduit like '"+id+"'";
            System.out.println(sql);
            stmt=con.createStatement();
            fin=stmt.executeQuery(sql);
            if(fin!=null){
                while(fin.next()){
                    ve=new Produit(fin.getString(1),fin.getString(2),fin.getString(3),fin.getDouble(4),fin.getString(5),0);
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
        return ve;
    }
    public static void insert_menu(String id,Connection con,int qt)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            String don="Insert into Produit_jour values('"+id+"','"+LocalDate.now().toString()+"',"+qt+")";            
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
             con.close();            
        }
    }
    public static int get_curseq(Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        int iaa=0;
        try{
            String dona="SELECT nextval('proseq')";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            while(fin.next()){
                iaa=fin.getInt(1);
            }
        }
        finally{
             con.close();            
        }
        return iaa;
    }
    public static void save(Produit pro,Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            con=new Postgres().getConnection();
            String dona="SELECT nextval('proseq')";
            stmt=con.prepareStatement(dona);            
            ResultSet fin=stmt.executeQuery();
            int iaa=0;
            while(fin.next()){
                iaa=fin.getInt(1);
            }
            String inserer="";
            String don="Insert into Produit values('PRO"+iaa+"','"+pro.getNom()+"','"+pro.getDescription()+"',"+pro.getPrix()+",'"+pro.getTag()+"')";            
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
             con.close();            
        }
    }
    public static void delete(String pro,Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            String don="delete from Produit where idProduit like '"+pro+"'";            
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
             con.close();            
        }
    }
    public static void update(Produit pro,Connection con)throws SQLException,Exception{
        PreparedStatement stmt=null;
        try{
            String don="update Produit set prix="+pro.getPrix()+" where idProduit like '"+pro.getId()+"'";            
            stmt=con.prepareStatement(don);
            System.out.println(don);
            stmt.executeUpdate();
        }
        finally{
             con.close();            
        }
    }    
}
