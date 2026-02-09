package Examen;


class ProduitA extends Produit {
    public ProduitA(int id, double prixHT, int quantite) { 
    	super(id, prixHT, quantite); 
    	}
    
    public double prix() {
    	return (prixHT * quantite) * 1.16;
    	}
}
