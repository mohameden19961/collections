package Examen;


public class Test {
    public static void main(String[] args) {
        try {
            // Test de l'exception
            Utilisateur u = new Utilisateur(1, "Ali", "ali_login", "12345"); // Va lever l'exception
            
            // Test du Panier
            Panier monPanier = new Panier();
            monPanier.ajouterProduit(new ProduitA(101, 100.0, 2)); // 200 + 16% = 232
            monPanier.ajouterProduit(new ProduitB(102, 50.0, 1));  // 50 + 20% = 60

            System.out.println("Total à payer : " + monPanier.totalPaiement() + " DT");
        } catch (IncorrectPass e) {
            System.out.println("Erreur Utilisateur : " + e.getMessage());
        }

       
    }
}


