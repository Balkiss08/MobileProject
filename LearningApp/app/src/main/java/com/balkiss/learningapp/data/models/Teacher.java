package com.balkiss.learningapp.data.models;

public class Teacher extends User {
    private boolean isAdmin; // un enseignant peut être admin ou non

    public Teacher(String id, String nom, String prenom, String email,
                   String motDePasse, String telephone, boolean isAdmin) {
        super(id, nom, prenom, email, motDePasse, telephone, Role.TEACHER);
        this.isAdmin = isAdmin;
    }

    @Override
    public boolean seConnecter(String email, String motDePasse) {
        if (this.getEmail().equals(email) && this.getMotDePasse().equals(motDePasse)) {
            System.out.println("Enseignant " + getNom() + " connecté avec succès");
            return true;
        } else {
            System.out.println("Échec de connexion: identifiants incorrects");
            return false;
        }
    }

    public static Teacher creerCompte(String id, String nom, String prenom,
                                      String email, String motDePasse, String telephone, boolean isAdmin) {
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
        if (motDePasse.length() < 8) {
            throw new IllegalArgumentException("Mot de passe enseignant trop court (minimum 8 caractères)");
        }
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
        if (prenom == null || prenom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }

        Teacher teacher = new Teacher(id, nom, prenom, email, motDePasse, telephone, isAdmin);
        System.out.println("Compte enseignant créé pour: " + nom + " " + prenom + " (Admin: " + isAdmin + ")");
        return teacher;
    }

    public boolean isAdmin() { return isAdmin; }

    public void setAdmin(boolean admin) { isAdmin = admin; }
}
