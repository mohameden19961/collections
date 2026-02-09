package Examen;

public abstract class Produit implements Comparable<Produit> {
    public int id;
    public double prixHT;
    public int quantite;

    public Produit(int id, double prixHT, int quantite) {
        this.id = id;
        this.prixHT = prixHT;
        this.quantite = quantite;
    }

    public abstract double prix();

    @Override
    public int compareTo(Produit p) {
       
    	if(this.id < p.id) {
    		return -1;
    	}else if(this.id > p.id) {
    		return 1;
    	}else {
    		return 0;
    	}
       
    }
}
