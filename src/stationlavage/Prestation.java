/*
 * ============================================================
 *  Projet  : Station de lavage - TP Conception et Programmation Objet
 *  Fichier : Prestation.java
 *  Auteurs : CADET Marine - BISSON Emma - DELAVYS Melanie - KANESALINGAM Nivaida
 *  Groupe  : 1
 *  Date de remise : 17 décembre 2026
 * ============================================================
 */
package stationlavage;

/**
 *Classe mère de toutes les prestations. Une prestation comprend au minimum un lavage et un séchage.
 */
public class Prestation {
    private static int nbVehicules = 0;
    
    //Attributs 
    protected String categorieVehicule;
    protected int idVehicule;
    protected double prix;
    
    //Constructeur
    
    public Prestation(String categorieVehicule){
        this.categorieVehicule = categorieVehicule;
        nbVehicules++;
        this.idVehicule = nbVehicules;
        this.prix = 0;
    }
    
    // Calcul des prix 
    
    //Lavage : 20 € pour A, une majoration de 50% pour B, +75% pour C.
    public double lavage(){
        if(categorieVehicule.equals("B")){
            return 20 * 1.5;
        }else if (categorieVehicule.equals("C")){
            return 20 * 1.75;
        }else{
            return 20;
        }
    }
    
    //Séchage : 10 € pour A, une majoration de 5% pour B, +10% pour C.
    public double sechage(){
        if(categorieVehicule.equals("B")){
            return 10 * 1.05;
        }else if (categorieVehicule.equals("C")){
            return 10 * 1.10;
        }else{
            return 10;
        }
    }
    
    //Prix total : lavage + sechage
    
    public double nettoyage(){
        prix = lavage()+ sechage();
        return prix;
    }

    @Override
    public String toString(){
        return "véhicule n°" + idVehicule + ", catégorie " + categorieVehicule;
    }

}