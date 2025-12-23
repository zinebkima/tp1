package exercice3;

public class Article {
		private String nom;
		private double prix;
		public Article(String n,double p) {
			this.nom=n;
			this.prix=p;	
		}
		public double getPrix(){
			  return prix;
		  }
		
		public void tostring() {
			 System.out.println(nom);
			 System.out.println(prix);
		}
}
		

