package Examen;


import java.util.TreeSet;
import java.util.Iterator;

public class Panier {
    private TreeSet<Produit> produits = new TreeSet<>();

    // Getters et Setters demandés
    public TreeSet<Produit> getProduits() { 
    	return produits; 
    }
    
    public void setProduits(TreeSet<Produit> produits) {
    	this.produits = produits;
    	}

    public void ajouterProduit(Produit p) {
        produits.add(p);
    }

    // Question 3 : Méthode totalPaiement
    public double totalPaiement() {
        double total = 0;
        Iterator<Produit> it = produits.iterator();
        while(it.hasNext()) {
            total += it.next().prix();
        }
        return total;
    }
}