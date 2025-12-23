package exercice3;

public class Panier {
    private Article[] articles;
    private int nombreArticles;

    public Panier() {
        articles = new Article[5];
        nombreArticles = 0;
    }

    public void ajouterArticle(Article article) {
        if (nombreArticles < articles.length) {
            articles[nombreArticles++] = article;
        } else {
            System.out.println("Panier plein, impossible d'ajouter un autre article.");
        }
    }

    public double calculerTotal() {
        double total = 0;
        for (int i = 0; i < nombreArticles; i++) {
            total += articles[i].getPrix();
        }
        return total;
    }

    public void afficherPanier() {
        for (int i = 0; i < nombreArticles; i++) {
            System.out.println(articles[i]);
        }
    }
}

