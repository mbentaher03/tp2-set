package lesolletions2;
import java.util.Objects;

public class Article {
   private String reference ; 
   private double prixht ; 
   private double tauxtva ;
public Article(String reference, double prixht, double tauxtva) {
	super();
	this.reference = reference;
	this.prixht = prixht;
	this.tauxtva = tauxtva;
}
public String toString() {
	return "Artcile [reference=" + reference + ", prixht=" + prixht + ", tauxtva=" + tauxtva + "]";
}
public String getReference() {
	return reference;
}
public void setReference(String reference) {
	this.reference = reference;
}
public double getPrixht() {
	return prixht;
}
public void setPrixht(double prixht) {
	this.prixht = prixht;
}
public double getTauxtva() {
	return tauxtva;
}
public void setTauxtva(double tauxtva) {
	this.tauxtva = tauxtva;
}
@Override
public boolean equals(Object o) {

    if (this == o) {
        return true;
    }
    if (o == null ||!(o instanceof Article)) {
        return false;
    }
    Article article = (Article) o;
    if(reference == null) {
    	return article.reference == null ;
    }else
    {
    	return reference.equals(article.reference);
    }
}
   public int hashCode() {
	   return (int)prixht ; 
   }
  // public int hashCode1() {
   //    return Objects.hash(reference, prixht, tauxtva);
   //}
}
