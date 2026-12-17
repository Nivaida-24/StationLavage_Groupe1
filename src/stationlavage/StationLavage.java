/*
 * ============================================================
 *  Projet  : Station de lavage - TP Conception et Programmation Objet
 *  Fichier : StationLavage.java (programme principal)
 *  Auteurs : CADET Marine - BISSON Emma - DELAVYS Melanie - KANESALINGAM Nivaida
 *  Groupe  : 1
 *  Date de remise : 17 décembre 2026
 * ============================================================
 */
package stationlavage;
public class StationLavage {
    public static void main(String[] args) {
        //1.Prestation et prix
        System.out.println("Prestations");
        Prestation p1 = new PrestationExpress("A",true);
        Prestation p2 = new PrestationSale("B");
        Prestation p3 = new PrestationTresSale("A",3);
        System.out.println(p1 + " -> " + p1.nettoyage() + " €");  
        System.out.println(p2 + " -> " + p2.nettoyage() + " €");
        System.out.println(p3 + " -> " + p3.nettoyage() + " €");
        
    }
    
}
