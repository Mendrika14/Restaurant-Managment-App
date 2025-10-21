/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author MON PC
 */
public class Achat extends Model{
    private String client;
    private String produit;
    private int prix;
    private String date;
    private int quantite;
    public Achat(){
            this.client = "";
        this.produit = "";
    }
    public Achat(String client, String produit, int prix, String date, int quantite) {
        this.client = client;
        this.produit = produit;
        this.prix = prix;
        this.date = date;
        this.quantite = quantite;
    }
    public Achat(String id,String client, String produit, int prix, String date, int quantite) {
        this.client = client;
        this.setId(id);
        this.produit = produit;
        this.prix = prix;
        this.date = date;
        this.quantite = quantite;
    }
    public String getClient() {
        return client;
    }

    public String getProduit() {
        return produit;
    }

    public int getPrix() {
        return prix;
    }

    public String getDate() {
        return date;
    }
    public int getQuantite() {
        return quantite;
    }    
    
}
