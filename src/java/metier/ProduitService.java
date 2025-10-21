/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metier;

import connection.Postgres;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Vector;
import model.*;

/**
 *
 * @author PC
 */
public class ProduitService{
    public static void Insert(String mdp,String nom,String age,String tag)throws Exception{
        Produit aa=new Produit(mdp,nom,Integer.parseInt(age),tag);
        Connection con=new Postgres().getConnection();
        ProduitDao.save(aa,con);
    }
    public static void insert_menu(String id,int qt)throws Exception{
        Connection con=new Postgres().getConnection();
        Vector<Produit> pro=ProduitDao.get_menu(null,con);
        boolean aza=true;
        for(int i=0;i<pro.size();i++){
            if(pro.get(i).getId().compareTo(id)==0){
                aza=false;
            }
        }
        if(aza && qt>0){
            ProduitDao.insert_menu(id,con,qt);
        }
        else{
            throw new Exception("Deja presnet au Menu du Jour ou le quantite est insuffisant");
        }
    }
    public static void update(Produit pro)throws Exception{
        Connection con=null;
        try{
            con=new Postgres().getConnection();
            ProduitDao.update(pro, con);
        }
        finally{
            con.close();
        }
    }
    public static Vector<Produit> get_menu_trier(String search)throws Exception{
        String[] taba=search.split("/");
        Connection con=null;
        Vector<Produit> achat=null;
        try{
            con=new Postgres().getConnection();
            for(int i=0;i<taba.length;i++){
                achat=ProduitService.get_search(taba[i]);
                if(achat!=null){
                    break;
                }
            }
            int ver=0;
            Vector<Produit> current=ProduitDao.get_menu(null, con);
            for(int i=0;i<current.size();i++){
                ver=0;
                for(int j=0;j<achat.size();j++){
                    System.out.println(achat.get(j).getId()+"   dddddddddddddddddddddddd    zjnd  "+current.get(i).getId());
                    if(achat.get(j).getId().compareTo(current.get(i).getId())==0){
                      ver=1;
                      break;
                    }                
                }
                if(ver==0){
                    achat.add(current.get(i));
                }
            }
        }
        finally{
                con.close();
        }
        return achat;
    }
    public static Vector<Produit> get_search(String search)throws Exception{
        String[] taba=search.split(",");
        Connection con=null;
        Vector<Produit> achat=null;
        try{
            con=new Postgres().getConnection();
            Vector<Produit> pro=ProduitDao.get_menu(null,con);
            achat=new Vector<Produit>();
            if(taba.length==0){
                for(int i=0;i<pro.size();i++){
                    if(ProduitService.match(search,pro.get(i))){
                        achat.add(pro.get(i));
                    }
                }
            }
            else{
                for(int j=0;j<taba.length;j++){
                    for(int i=0;i<pro.size();i++){
                        if(ProduitService.match(search,pro.get(i))){
                            achat.remove(pro.get(i));
                            achat.add(pro.get(i));
                        }
                    }            
                }
            }
        }
        finally{
            con.close();
        }
//        int count=0;
//        for(int i=0;i<pro.size();i++){
//            count=0;
//            for(int j=0;j<achat.size();j++){        
//                if(pro.get(i)==achat.get(j)){
//                    count++;
//                    break;
//                }
//            }
//            if(count==0){
//                achat.add(pro.get(i));
//            }
//        }
        return achat;
    }
    public static boolean match(String search,Produit a){
        String[] tab=a.getTag().split(",");
        for(int i=0;i<tab.length;i++){
            if(search.toUpperCase().contains(tab[i].toUpperCase())){
                return true;
            }
        }
        return false;
    
    }
    public static Vector<Produit> get_produit() throws SQLException,Exception{
        Connection con=null;
        con=new Postgres().getConnection();
        Vector<Produit> ve=ProduitDao.get_produit(con);
        return ve;
    }
    public static Vector<Produit> get_favori() throws SQLException,Exception{
        Connection con=null;
        con=new Postgres().getConnection();
        Vector<Produit> ve=ProduitDao.get_favori(con);
        return ve;
    }
    public static void delete(String por)throws SQLException,Exception{
        Connection con=null;
        con=new Postgres().getConnection();        
        ProduitDao.delete(por, con);
    }
    public static Produit find_produit(String id) throws SQLException,Exception{
        Produit pro=ProduitDao.find_produit(id,new Postgres().getConnection()) ;
        return pro;
    }
}
