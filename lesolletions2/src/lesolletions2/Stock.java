package lesolletions2;
import java.util.*;

public class Stock {
	
private HashSet< Article> articles ;
	public Stock () {
		articles = new HashSet<>();
	}
	public void ajouter(String r,double p,double t) {
	Article a = new Article (r , p , t);
	articles.add(a) ; 
	}
    public Article Retourner(String r) {
        for (Article a : articles) {
            if (a.getReference().equals(r)) {
                return a;
            }
        }
        return null; 
    }
    public void supprimer(String r) {
        Article a = Retourner(r);
        if (a != null) {
            articles.remove(a);
        }	
    }
    public void afficher() {
        for (Article a : articles) {
            System.out.println(a);
        }
    }
}
 
