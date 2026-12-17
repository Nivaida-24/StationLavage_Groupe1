package stationlavage;

public final class Constantes {
    public static final int NB_MAX_CLIENTS = 100;
    public static final int NB_JOURS = 7;
    public static final int HEURE_OUVERTURE = 10;
    public static final int HEURE_FERMETURE = 18;
    public static final int NB_CRENEAUX = (HEURE_FERMETURE - HEURE_OUVERTURE) * 2;

    private Constantes() {
    }
}
