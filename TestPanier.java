package exercice3;

public class TestPanier {

	public static void main(String[] args) {
		Article a1 = new Article("Livre", 120);
        Article a2 = new Article("Stylo", 10);
        Article a3 = new Article("Cahier", 30);

        Panier panier = new Panier();
        panier.ajouterArticle(a1);
        panier.ajouterArticle(a2);
        panier.ajouterArticle(a3);

        panier.afficherPanier();
        System.out.println("Total: " + panier.calculerTotal() + " DH");
     }
	}


