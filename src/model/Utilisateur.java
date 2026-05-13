package model;

public abstract class Utilisateur {

    private int    id;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String type;

    public Utilisateur(int id, String nom, String prenom, String email, String motDePasse, String type) {
        this.id         = id;
        this.nom        = nom;
        this.prenom     = prenom;
        this.email      = email;
        this.motDePasse = motDePasse;
        this.type       = type;
    }

    public Utilisateur(String nom, String prenom, String email, String motDePasse, String type) {
        this.nom        = nom;
        this.prenom     = prenom;
        this.email      = email;
        this.motDePasse = motDePasse;
        this.type       = type;
    }

    public int    getId()         { return id; }
    public String getNom()        { return nom; }
    public String getPrenom()     { return prenom; }
    public String getEmail()      { return email; }
    public String getMotDePasse() { return motDePasse; }
    public String getType()       { return type; }
    public void setId(int id)                 { this.id         = id; }
    public void setNom(String nom)            { this.nom        = nom; }
    public void setPrenom(String prenom)      { this.prenom     = prenom; }
    public void setEmail(String email)        { this.email      = email; }
    public void setMotDePasse(String mdp)     { this.motDePasse = mdp; }
    public void setType(String type)          { this.type       = type; }

    public abstract String getRole();
    @Override
    public String toString() {
        return "Utilisateur [id=" + id + ", nom=" + nom + ", prenom=" + prenom
                + ", email=" + email + ", type=" + type + "]";
    }
}