/*
 * ============================================================
 *  Projet  : Station de lavage - TP Conception et Programmation Objet
 *  Fichier : RendezVous.java
 *  Auteurs : CADET Marine - BISSON Emma - DELAVYS Melanie - KANESALINGAM Nivaida
 *  Groupe  : 1
 *  Date de remise : 17 décembre 2026
 * ============================================================
 */
package stationlavage;

/**
 *
 * @author nivai_aoxplvk
 */
public class RendezVous {
    // Attributs
    private static int nbRDV = 0;
    private int idRDV;
    private Client client;
    private Prestation prestation;
    private double prix;
    
    //Constructeur
    public RendezVous(Client client,Prestation prestation,double prix){
        nbRDV++ ;
        this.idRDV = nbRDV;
        this.client = client;
        this.prestation = prestation;
        this.prix = prix;
    }
    
    //Getters
    public Client getClient(){
        return client;
    }
    
    public Prestation getPrestation(){
            return prestation;
    }

    public double getPrix(){
        return prix;
    }
    
    @Override
    public String toString(){
        return "RDV n°"+idRDV+":"+client.getNomClient()+"-"+prestation+"-"+prix+"€";
    }



        
}
