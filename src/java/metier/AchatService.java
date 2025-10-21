/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metier;

import connection.Postgres;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Vector;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import model.Achat;
import model.AchatDao;
import model.Produit;
import model.ProduitDao;

/**
 *
 * @author MON PC
 */
public class AchatService {
    public static Vector<Achat> find_achat(String idClient)throws Exception{
        Vector<Achat> achat=new Vector<Achat>();
        Connection con=null;
        try{
            con=new Postgres().getConnection();


            Vector<Achat> all=AchatDao.get_achat(con);
            for(int i=0;i<all.size();i++){
                LocalDate a1=LocalDate.now();            
                String[] area=all.get(i).getDate().split(" ");
                System.out.println();
                if(all.get(i).getClient().compareTo(idClient)==0 && a1.toString().compareTo(all.get(i).getDate().toString())==0 && (AchatDao.get_last_achat(idClient,con)==null || AchatDao.get_last_achat(idClient,con).isEqual(LocalDate.parse(area[0]))==false)){
                    achat.add(all.get(i));                
                }
            }
        }
        finally{
            con.close();
        }
        return achat; 
    }
    public static LocalDate get_last_achat(String idCLient)throws SQLException,Exception{
        Connection con=new Postgres().getConnection();
        return AchatDao.get_last_achat(idCLient, con);
    }
    public static Vector<Achat> find_achat_now(String now)throws Exception{
        Vector<Achat> achat=new Vector<Achat>();
        Connection con=new Postgres().getConnection();
        Vector<Achat> all=AchatDao.get_achat(con);
        if(now.compareTo("")==0){
            return all;
        }
        for(int i=0;i<all.size();i++){
            if(all.get(i).getDate().compareTo(now)==0){
                achat.add(all.get(i));
            }
        }
        return achat;
    }
    public static int get_current(String pro,Connection con)throws Exception{
        Vector<Achat> apo=AchatDao.get_achat(con);
        int size=0;
        Vector<Produit> proa=ProduitDao.get_menu(pro, con);
        for(int i=0;i<apo.size();i++){
                    System.out.println(apo.get(i).getId()+" xx "+pro+"   "+LocalDate.now().toString()+"   "+apo.get(i).getDate());
            if(apo.get(i).getProduit().compareTo(proa.get(0).getNom())==0 && LocalDate.now().toString().compareTo(apo.get(i).getDate())==0){
                size+=apo.get(i).getQuantite();
            }
        }
        System.out.print(proa.get(0).getQt()+" xx "+size);
        size=proa.get(0).getQt()-size;
        return size;
    }
    public static void save(String id,String pro,String nombre,HttpServletResponse oka)throws Exception{
        Connection con=null;
        try{
            con=new Postgres().getConnection();
            Produit proa=ProduitDao.find_produit(pro,con);
            
            Cookie c = new Cookie("fave",proa.getTag().replaceAll(",","/"));
            oka.addCookie(c);
            int sii=AchatService.get_current(pro, con);
            LocalDate a1=LocalDate.now();            
            if(sii<Integer.parseInt(nombre)){
                throw new Exception("Desole! Il ne reste plus que "+Math.abs(sii)+" dans nos stock ");
            }        
            if(AchatDao.get_last_achat(id,con)!=null && AchatDao.get_last_achat(id,con).isEqual(LocalDate.now())){
                throw new Exception("Desole! vous devez attendre demain");
            }
            if(sii>=Integer.parseInt(nombre) && ( AchatDao.get_last_achat(id,con)==null || AchatDao.get_last_achat(id,con).isEqual(LocalDate.now())==false)){
                Achat proap=new Achat(id,pro,0,"",Integer.parseInt(nombre));
                AchatDao.save(proap,con);
            }
        }
        finally{
            con.close();
        }
    } 
    public static void degister(String idf)throws Exception{
        Connection con=null;
        try{
            con=new Postgres().getConnection();
            if(AchatService.existe(idf)){
                AchatDao.delete(idf,con);
            }
        }
        finally{
            con.close();
        }
    }
    public static Vector<Achat> vente_now()throws Exception{
        Connection con=null;
        Vector<Achat> aaa=null; 
        try{
            con=new Postgres().getConnection();
            aaa=AchatDao.liste_vente(con);
            aaa.add(new Achat());
            
        }
        finally{
            con.close();
        }
        return aaa;
    }
//       public static void commander(String id,String idProduit)throws Exception{

    public static void commander(String id)throws Exception{
        Connection con=new Postgres().getConnection();
        try{
            LocalTime time1=LocalTime.parse("18:00:00");
            LocalTime time2=LocalTime.parse("06:00:00");
            LocalTime a1=LocalTime.now();
            if(time1.compareTo(a1)<0 || time2.compareTo(a1)>0 ){
                throw new Exception("Vous devez commander entre 6:00 et 18:00");
            }

            if(time1.compareTo(a1)>0 && time2.compareTo(a1)<0 &&( AchatDao.get_last_achat(id,con)==null || AchatDao.get_last_achat(id,con).isEqual(LocalDate.now())==false)){
                AchatDao.commander(id,con);
            }
        }
        finally{
            con.close();
        }
    }
    public static boolean existe(String ifd)throws Exception{
        Connection con=new Postgres().getConnection();
        Vector<Achat> ach=AchatDao.get_achat(con);
        for(int i=0;i<ach.size();i++){
            if(ach.get(i).getId().compareTo(ifd)==0){
                return true;
            }
        }
        return false;
    }
}
