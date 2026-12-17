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

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class StationLavage {
    public static void main(String[] args) {
        // Création de clients
        System.out.println("Clients");
        Client c1 = new Client(1, "Leclerc Alain","06 12 34 56 78", "leclerc.alain@email.com"); // client avec le mail
        Client c2 = new Client(2, "Dupont Léanne","06 98 76 54 32"); // client sans le mail
        System.out.println(c1);
        System.out.println(c2);

        //Prestation et prix
        System.out.println("Prestations");
        Prestation p1 = new PrestationExpress("A",true);
        Prestation p2 = new PrestationSale("B");
        Prestation p3 = new PrestationTresSale("A",3);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        //Rendez-vous
        System.out.println();
        System.out.println("Rendez-vous");
        RendezVous r = new RendezVous(c1, p1,p1.nettoyage());
        System.out.println(r);

        // Etablissement
        System.out.println();
        System.out.println("Etablissement");
        Etablissement e = new Etablissement("Station de lavage");
        e.afficher();

        //Recherche d'un client
        System.out.println();
        System.out.println("Comparaison de clients");
        System.out.println("Leclerc après Dupont ? " + c1.placerApres(c2));
        System.out.println("Dupont après Leclerc ? " + c2.placerApres(c1));

        //Ajout de clients
        System.out.println();
        System.out.println("Ajout de clients");
        e.ajouter("Leclerc Alain","06 12 34 56 78","leclerc.alain@email.com");
        e.ajouter("Dupont Léanne","06 98 76 54 32");
        e.ajouter("Martin Paul","06 11 22 33 44");
        e.ajouter("Los Aj","06 76 54 32 10","los.aj@email.com");
        e.afficher();

        //Recherche d'un client
        System.out.println();
        System.out.println("Recherche d'un client");
        System.out.println("Dupont Léanne : " + e.rechercher("Dupont Léanne","06 98 76 54 32"));
        System.out.println("Durand Marc   : " + e.rechercher("Durand Marc", "06 00 00 00 00"));

        //Calcul des prix 
        System.out.println();
        System.out.println("Calcul des prix");
        System.out.println(p1 + " -> " + p1.nettoyage() + " €");  
        System.out.println(p2 + " -> " + p2.nettoyage() + " €");
        System.out.println(p3 + " -> " + p3.nettoyage() + " €");

        //Ajout de rendez-vous
        System.out.println();
        System.out.println("Ajout de rendez-vous");
        Client c3 = e.rechercher("Martin Paul","06 11 22 33 44");
        c2 = e.rechercher("Dupont Léanne","06 98 76 54 32");
        c1 = e.rechercher("Leclerc Alain","06 12 34 56 78");

        LocalDate jour = LocalDate.now().plusDays(1);
        if(jour.getDayOfWeek() == DayOfWeek.MONDAY){
            jour = jour.plusDays(1);
        }

        System.out.println(e.ajouter(c1,LocalDateTime.of(jour,LocalTime.of(10,0)),"A",true));
        System.out.println(e.ajouter(c2,LocalDateTime.of(jour,LocalTime.of(10,30)),"B"));
        System.out.println(e.ajouter(c2,LocalDateTime.of(jour,LocalTime.of(14,0)),"A",3));

        System.out.println();
        e.afficher();

        //Recherche d'un rendez-vous
        System.out.println();
        System.out.println("Recherche d'un créneau pour un jour donné");
        System.out.println("Créneau choisi : " + e.rechercher(jour));

        System.out.println("Recherche d'un créneau pour une heure");
        System.out.println("Créneau choisi : " + e.rechercher(LocalTime.of(10,0)));
    }
}

