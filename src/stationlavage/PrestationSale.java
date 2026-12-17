/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stationlavage;

/**
 *
 * @author nivai_aoxplvk
 */
public class PrestationSale extends Prestation{
    //Constructeurs
    public PrestationSale(String categorieVehicule){
        super(categorieVehicule);
    }
    
    //Méthodes propres
    //Prélavage : 5 € pour A, majoration de 50% pour B, majoration de 75% pour C
    public double prelavage() {
        if (categorieVehicule.equals("B")) {
            return 5 * 1.5;
        } else if (categorieVehicule.equals("C")) {
            return 5 * 1.75;
        } else {
            return 5;
        }
    }
    
    //Méthodes redéfinies
    //Prix total : prélavage + lavage + séchage + intérieur( inclus)
    @Override
    public double nettoyage(){
        prix = prelavage() + lavage() + sechage();
        if (categorieVehicule.equals("C")){
            prix = prix + 40;
        }else{
            prix = prix + 30;
        }
        return prix;
    }
    
    @Override
    public String toString(){
        return "Sale("+ super.toString()+")";
    }
}
