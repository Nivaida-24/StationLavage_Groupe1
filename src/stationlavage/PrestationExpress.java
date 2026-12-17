/*
 * ============================================================
 *  Projet  : Station de lavage - TP Conception et Programmation Objet
 *  Fichier : PrestationExpress.java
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
public class PrestationExpress extends Prestation{
    // Attributs
    private boolean nettoyageInterieur;
    // Constructeurs 
    public PrestationExpress(String categorieVehicule, boolean nettoyageInterieur){
        super(categorieVehicule);
        this.nettoyageInterieur = nettoyageInterieur;
    }
    
    //Getters
    public boolean isNettoyageInterieur(){
        return nettoyageInterieur;
    }
    
    //Méthodes
    @Override
    public double nettoyage(){
        prix = lavage()+ sechage();
        if(nettoyageInterieur){
            if(categorieVehicule.equals("C")){
                prix = prix + 40;
            }else{
                prix = prix + 30;
            }
        }
        return prix;
    }
    
    @Override
    public String toString(){
        String interieur = nettoyageInterieur ? "oui":"non";
        return "Express (" + super.toString()+",intérieur :"+interieur +")";
    }
}
