package com.balkiss.learningapp.data.models;

public class Admin extends User {

    public Admin(String id, String nom, String prenom, String email,
                 String motDePasse, String telephone) {
        super(id, nom, prenom, email, motDePasse, telephone, Role.ADMIN);
    }

    public void blockUser(User user) {
        if (user.getRole() != Role.ADMIN) {
            user.setBlocked(true);
            System.out.println(user.getNom() + " a été bloqué par l’administrateur " + this.getNom());
        } else {
            System.out.println("Un admin ne peut pas bloquer un autre admin !");
        }
    }

    public void deleteUser(User user) {
        if (user.getRole() != Role.ADMIN) {
            System.out.println(user.getNom() + " a été supprimé par l’administrateur " + this.getNom());
        } else {
            System.out.println("Un admin ne peut pas supprimer un autre admin !");
        }
    }

    @Override
    public boolean seConnecter(String email, String motDePasse) {
        if (this.getEmail().equals(email) && this.getMotDePasse().equals(motDePasse)) {
            System.out.println("Administrateur " + getNom() + " connecté avec succès");
            return true;
        } else {
            System.out.println("Échec de connexion pour l’administrateur : identifiants incorrects");
            return false;
        }
    }
}
