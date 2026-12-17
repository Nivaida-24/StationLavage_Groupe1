/*
 * ============================================================
 *  Projet  : Station de lavage - TP Conception et Programmation Objet
 *  Fichier : PrestationTresSale.java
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
public class PrestationTresSale extends PrestationSale{
    //Attributs 
    private int typeSalissure;
    
    //Constructeur
    public PrestationTresSale(String categorieVehicule, int typeSalissure){
        super(categorieVehicule);
        this.typeSalissure = typeSalissure;
    }
    
    //Méthode rédéfinies
    // Surcoût selon le type de salissure : 
    // 1 -> 3 €; 2 -> 4€ ; 3 -> 5 € et 4 -> 6€
    // Il est ajouté au prélavage et au lavage
    
    @Override
    public double prelavage(){
        return super.prelavage() + (typeSalissure + 2);
    }
    
    @Override
    public double lavage(){
        return super.lavage()+(typeSalissure + 2);
    }
    
    @Override
    public double nettoyage(){
        return super.nettoyage();
    }
    
    @Override
    public String toString(){
        return "Très sale(véhicule n°"+idVehicule+",categorie"+ categorieVehicule+",salissure type"+typeSalissure+")";
    }
}

