package Examen;

public class Utilisateur {
    private int id;
    private String nom, login, password;

    public Utilisateur(int id, String nom, String login, String password) throws IncorrectPass {
        if (password.length() < 5) {
            throw new IncorrectPass("Le mot de passe doit contenir au moins 5 caractères !");
        }
        this.id = id;
        this.nom = nom;
        this.login = login;
        this.password = password;
    }
}
