package lesolletions2;

public class m {

	public static void main(String[] args) {
		Stock s = new Stock (); 
		s.ajouter("Article",100,0.7);
		s.ajouter("Article1",120,0.75);
		s.ajouter("Article2",140,0.8);
	    System.out.print("srock avant la suppressison :");
        s.afficher();
        s.supprimer("Article2");
        System.out.println("Stock apres la suppression ");
        s.afficher();
        System.out.println("ajouter un article existant ");
        s.ajouter("Article",100,0.7);
        s.afficher();
	}

}
