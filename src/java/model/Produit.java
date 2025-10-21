/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author PC
 */
public class Produit extends Model{
    private String nom;
    private String description;
    private double prix;
    private String tag;
    private int qt;

    public int getQt() {
        return qt;
    }
    public Produit(String nom, String description, double prix,String tag) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.tag=tag;
    }

    public Produit(String id,String nom, String description, double prix,String tag,int qt) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.setId(id);
        this.tag=tag;
        this.qt=qt;
    }    

//    public Produit(String nom, String description, double prix, String tag, int qt) {
//        this.nom = nom;
//        this.description = description;
//        this.prix = prix;
//        this.tag = tag;
//        this.qt = qt;
//    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String getDescription() {
        return description;
    }
    
}
