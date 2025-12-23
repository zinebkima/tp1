package exercice4;

public class Utilisateur {

	private String nom;
    private static int compteurUtilisateurs = 0;

    public Utilisateur(String nom) {
        this.nom = nom;
        compteurUtilisateurs++;
    }

    public static int getCompteurUtilisateurs() {
        return compteurUtilisateurs;
    }
}
