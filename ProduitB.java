package Examen;

public class ProduitB extends Produit {
	
    public ProduitB(int id, double prixHT, int quantite) { 
    	super(id, prixHT, quantite);
    }
    
    public double prix() { 
    	return (prixHT * quantite) * 1.20; 
    }
}
