package com.balkiss.learningapp.data.models;

public abstract class User {
    private String id;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String telephone;
    private Role role;
    private boolean isBlocked;

    public User(String id, String nom, String prenom, String email, String motDePasse,
                String telephone, Role role) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.telephone = telephone;
        this.role = role;
        this.isBlocked = false;
    }

    public abstract boolean seConnecter(String email, String motDePasse);

    public void seDeconnecter() {
        System.out.println(nom + " s'est déconnecté avec succès");
    }

    public boolean modifierMotDePasse(String ancienMdp, String nouveauMdp) {
        if (this.motDePasse.equals(ancienMdp)) {
            this.motDePasse = nouveauMdp;
            return true;
        }
        return false;
    }

    // --- Getters / Setters ---
    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }

    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }

    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getMotDePasse() { return motDePasse; }

    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public String getTelephone() { return telephone; }

    public void setTelephone(String telephone) { this.telephone = telephone; }

    public Role getRole() { return role; }

    public void setRole(Role role) { this.role = role; }

    public boolean isBlocked() { return isBlocked; }

    public void setBlocked(boolean blocked) { isBlocked = blocked; }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", blocked=" + isBlocked +
                '}';
    }
}
