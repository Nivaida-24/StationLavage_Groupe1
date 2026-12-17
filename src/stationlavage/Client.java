/*
 * ============================================================
 *  Projet  : Station de lavage - TP Conception et Programmation Objet
 *  Fichier : Client.java
 *  Auteurs : CADET Marine - BISSON Emma - DELAVYS Melanie - KANESALINGAM Nivaida
 *  Groupe  : 1
 *  Date de remise : 17 décembre 2026
 * ============================================================
 */
package stationlavage;

/**
 *  Le client de la station de lavagae
 */
public class Client {
    //Attributs
    private int numClient;
    private String nomClient;
    private String numTel;
    private String email; 
    
    //Constructeurs
    
    //** Client avec une adresse éléctronique.*/
    public Client(int numClient,String nomClient,String numTel, String email){
        this.numClient = numClient;
        this.nomClient = nomClient;
        this.numTel = numTel;
        this.email = email;
    }
    
    /** Client sans adresse électronique.*/
    public Client(int numClient, String nomClient, String numTel){
        this(numClient,nomClient,numTel,null);
    }
    
    // Getters
    public int getNumClient(){
        return numClient;
    }
    
    public String getNomClient(){
        return nomClient;
    }
    
    public String getNumTel(){
        return numTel;
    }
    
    public String getEmail(){
        return email;
    }
    
    
    
    
}
