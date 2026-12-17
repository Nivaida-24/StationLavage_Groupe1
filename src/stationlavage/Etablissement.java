/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stationlavage;

import static stationlavage.Constantes.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

/**
 *
 * @author nivai_aoxplvk
 */
public class Etablissement {
    private static int compteurId = 0;
    private int idEtablissement;
    private String nomEtablissement;
    private int nbClients;
    private Client[] clients;
    private RendezVous[][] planning;

    // constructeur
    public Etablissement(String nomEtablissement) {
        compteurId++;
        this.idEtablissement = compteurId;
        this.nomEtablissement = nomEtablissement;
        this.nbClients = 0;
        this.clients = new Client[NB_MAX_CLIENTS];
        this.planning = new RendezVous[NB_CRENEAUX][NB_JOURS];
    }

    // afficher()
    public void afficher() {
        System.out.println("Établissement n°" + idEtablissement + " : " + nomEtablissement);

        System.out.println("Clients (" + nbClients + ") :");
        if (nbClients == 0) {
            System.out.println("aucun client");
        }

        //pour chaque client :
        for (int i = 0; i < nbClients; i++) {
            Client client = clients[i];
            String email = (client.getEmail() != null) ? client.getEmail() : "pas d'email"; //on récupère le mail sinon "pas de mail"
            System.out.println("n°" + client.getNumClient() + " - " + client.getNomClient() + " - " + client.getNumTel() + " - " + email);
        }


        System.out.println("Planning des " + NB_JOURS + " prochains jours :");
        boolean planningVide = true;
        for (int jour = 1; jour < NB_JOURS + 1; jour++) {
            for (int creneau = 0; creneau < NB_CRENEAUX; creneau++) {
                if (planning[creneau][jour - 1] != null) {
                    LocalDate date = LocalDate.now().plusDays(jour);
                    LocalTime heure = LocalTime.of(HEURE_OUVERTURE, 0).plusMinutes(30 * creneau);
                    System.out.println("  " + date + " " + heure + " : " + planning[creneau][jour - 1]);
                    planningVide = false;
                }
            }
        }
        if (planningVide) {
            System.out.println("aucun rendez-vous");
        }
    }

    // rechercher()
    public Client rechercher(String nomClient, String numTel) {
        for (int i = 0; i < nbClients; i++) {
            Client client = clients[i];
            if (client.getNomClient().equals(nomClient) && client.getNumTel().equals(numTel)) {
                return client;
            }
        }
        return null;
    }

    //ajouter(nomClient, numTel)
    public Client ajouter(String nomClient, String numTel) {
        return ajouter(nomClient, numTel, null);
    }

    //ajouter(nomClient, numTel, email)
    public Client ajouter(String nomClient, String numTel, String email) {
        if (nbClients >= NB_MAX_CLIENTS) {
            return null;
        }

        Client nouveauClient = new Client(nbClients + 1, nomClient, numTel, email);

        int position = nbClients;
        while (position > 0 && clients[position - 1].getNomClient().compareTo(nomClient) > 0) {
            clients[position] = clients[position - 1];
            position--;
        }
        clients[position] = nouveauClient;
        nbClients++;
        return nouveauClient;
    }

    // rechercher(jour)
    public LocalDateTime rechercher(LocalDate jour) {
        int j = -1;
        for (int k = 1; k < NB_JOURS + 1; k++) {
            if (LocalDate.now().plusDays(k).equals(jour)) {
                j = k - 1;
            }
        }
        if (j == -1 || jour.getDayOfWeek() == DayOfWeek.MONDAY) {
            System.out.println("Jour non disponible.");
            return null;
        }

        boolean libre = false;
        System.out.println("Heures disponibles le " + jour + " :");
        for (int creneau = 0; creneau < NB_CRENEAUX; creneau++) {
            if (planning[creneau][j] == null) {
                System.out.println((creneau + 1) + " : " + LocalTime.of(HEURE_OUVERTURE, 0).plusMinutes(30 * creneau));
                libre = true;
            }
        }
        if (!libre) {
            System.out.println("Aucune heure disponible.");
            return null;
        }

        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
        } while (choix < 1 || choix > NB_CRENEAUX || planning[choix - 1][j] != null);

        return LocalDateTime.of(jour, LocalTime.of(HEURE_OUVERTURE, 0).plusMinutes(30 * (choix - 1)));
    }

    // rechercher(heure)
    public LocalDateTime rechercher(LocalTime heure) {
        int c = -1;
        for (int creneau = 0; creneau < NB_CRENEAUX; creneau++) {
            if (LocalTime.of(HEURE_OUVERTURE, 0).plusMinutes(30 * creneau).equals(heure)) {
                c = creneau;
            }
        }
        if (c == -1) {
            System.out.println("Heure non disponible.");
            return null;
        }

        boolean libre = false;
        System.out.println("Jours disponibles à " + heure + " :");
        for (int jour = 1; jour < NB_JOURS + 1; jour++) {
            LocalDate date = LocalDate.now().plusDays(jour);
            if (date.getDayOfWeek() != DayOfWeek.MONDAY && planning[c][jour - 1] == null) {
                System.out.println(jour + " : " + date);
                libre = true;
            }
        }
        if (!libre) {
            System.out.println("Aucun jour disponible.");
            return null;
        }

        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
        } while (choix < 1 || choix > NB_JOURS || LocalDate.now().plusDays(choix).getDayOfWeek() == DayOfWeek.MONDAY || planning[c][choix - 1] != null);
        return LocalDateTime.of(LocalDate.now().plusDays(choix), heure);
    }

    // ajouter(client, creneau, categorieVehicule, nettoyageInterieur)
    public RendezVous ajouter(Client client, LocalDateTime creneau, String categorieVehicule, boolean nettoyageInterieur) {
        int c = -1;
        int j = -1;
        for (int i = 0; i < NB_CRENEAUX; i++) {
            if (LocalTime.of(HEURE_OUVERTURE, 0).plusMinutes(30 * i).equals(creneau.toLocalTime())) {
                c = i;
            }
        }
        for (int k = 1; k < NB_JOURS + 1; k++) {
            if (LocalDate.now().plusDays(k).equals(creneau.toLocalDate())) {
                j = k - 1;
            }
        }
        if (c == -1 || j == -1 || creneau.getDayOfWeek() == DayOfWeek.MONDAY || planning[c][j] != null) {
            return null;
        }

        Prestation prestation = new PrestationExpress(categorieVehicule, nettoyageInterieur);
        RendezVous rdv = new RendezVous(client, prestation, prestation.nettoyage());
        planning[c][j] = rdv;
        return rdv;
    }

    // ajouter(client, creneau, categorieVehicule)
    public RendezVous ajouter(Client client, LocalDateTime creneau, String categorieVehicule) {
        int c = -1;
        int j = -1;
        for (int i = 0; i < NB_CRENEAUX; i++) {
            if (LocalTime.of(HEURE_OUVERTURE, 0).plusMinutes(30 * i).equals(creneau.toLocalTime())) {
                c = i;
            }
        }
        for (int k = 1; k < NB_JOURS + 1; k++) {
            if (LocalDate.now().plusDays(k).equals(creneau.toLocalDate())) {
                j = k - 1;
            }
        }
        if (c == -1 || j == -1 || creneau.getDayOfWeek() == DayOfWeek.MONDAY || planning[c][j] != null) {
            return null;
        }

        Prestation prestation = new PrestationSale(categorieVehicule);
        RendezVous rdv = new RendezVous(client, prestation, prestation.nettoyage());
        planning[c][j] = rdv;
        return rdv;
    }

    // ajouter(client, creneau, categorieVehicule, typeSalissure)
    public RendezVous ajouter(Client client, LocalDateTime creneau, String categorieVehicule, int typeSalissure) {
        int c = -1;
        int j = -1;
        for (int i = 0; i < NB_CRENEAUX; i++) {
            if (LocalTime.of(HEURE_OUVERTURE, 0).plusMinutes(30 * i).equals(creneau.toLocalTime())) {
                c = i;
            }
        }
        for (int k = 1; k < NB_JOURS + 1; k++) {
            if (LocalDate.now().plusDays(k).equals(creneau.toLocalDate())) {
                j = k - 1;
            }
        }
        if (c == -1 || j == -1 || creneau.getDayOfWeek() == DayOfWeek.MONDAY || planning[c][j] != null) {
            return null;
        }

        Prestation prestation = new PrestationTresSale(categorieVehicule, typeSalissure);
        RendezVous rdv = new RendezVous(client, prestation, prestation.nettoyage());
        planning[c][j] = rdv;
        return rdv;
    }
}
