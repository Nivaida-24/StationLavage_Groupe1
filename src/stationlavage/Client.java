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

    public boolean placerApres(Client clientCompare){
        int comp = nomClient.compareToIgnoreCase(clientCompare.getNomClient());
            if(comp == 0){
                return numTel.compareTo(clientCompare.numTel) > 0;
            }
            return comp > 0;
        }

    @Override
    public String toString(){
        String ch = "Client n°" + numClient + " : " + nomClient + " - tél : " + numTel;
        if (email != null) {
            ch = ch + " - email : " + email;
        }
        return ch;
    }
    
    
    
    
    
}
