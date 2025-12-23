package exercice4;

public class TestUtilisateur {

	public static void main(String[] args) {
		new Utilisateur("zineb");
        new Utilisateur("hamza");
        new Utilisateur("hafsa");

        System.out.println("Nombre total d'utilisateurs créés : "+ Utilisateur.getCompteurUtilisateurs());
	}

}
