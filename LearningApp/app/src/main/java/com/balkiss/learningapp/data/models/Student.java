package com.balkiss.learningapp.data.models;

public class Student extends User {

    public Student(String id, String nom, String prenom, String email,
                   String motDePasse, String telephone) {
        super(id, nom, prenom, email, motDePasse, telephone, Role.STUDENT);
    }

    @Override
    public boolean seConnecter(String email, String motDePasse) {
        if (this.getEmail().equals(email) && this.getMotDePasse().equals(motDePasse)) {
            System.out.println("Étudiant " + getNom() + " connecté avec succès");
            return true;
        } else {
            System.out.println("Échec de connexion: identifiants incorrects");
            return false;
        }
    }

    public static Student creerCompte(String id, String nom, String prenom,
                                      String email, String motDePasse, String telephone) {
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
        if (motDePasse.length() < 6) {
            throw new IllegalArgumentException("Mot de passe trop court (minimum 6 caractères)");
        }
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
        if (prenom == null || prenom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }

        Student student = new Student(id, nom, prenom, email, motDePasse, telephone);
        System.out.println("Compte étudiant créé pour: " + nom + " " + prenom);
        return student;
    }
}
