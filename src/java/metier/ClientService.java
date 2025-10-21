/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metier;

import connection.Postgres;
import java.sql.Connection;
import java.util.Vector;
import model.Client;
import model.ClientDao;

/**
 *
 * @author PC
 */
public class ClientService {
    public static String get_id(String email,String mdp)throws Exception{
        Connection con=new Postgres().getConnection();
        Vector<Client> liste=ClientDao.get_client(con);
        String ide=null;
        for(int i=0;i<liste.size();i++){
            System.out.println(liste.get(i).getEmail()+"        "+email);
            if(email.compareToIgnoreCase(liste.get(i).getEmail())==0 && mdp.compareToIgnoreCase(liste.get(i).getMdp())==0){
                ide=liste.get(i).getId();
            }
        }
        return ide;
    }
    public static void Insert(String email,String mdp,String nom,String prenom,String age,String adresse,String sexe)throws Exception{
        Connection con=new Postgres().getConnection();
        if(email.contains("@")){
            Client aa=new Client(email,mdp,nom,prenom,Integer.parseInt(age),adresse,sexe);
            ClientDao.save(aa,con);
        }
        else{
            throw new Exception("insertion impossible");
        }
    }
}
