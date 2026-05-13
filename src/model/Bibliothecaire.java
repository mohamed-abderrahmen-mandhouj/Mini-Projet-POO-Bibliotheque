package model;

public class Bibliothecaire extends Utilisateur {
    private String matricule;
    public Bibliothecaire(int id, String nom, String prenom, String email, String motDePasse, String matricule) {
        super(id, nom, prenom, email, motDePasse, "bibliothecaire");
        this.matricule = matricule;
    }

    public Bibliothecaire(String nom, String prenom, String email, String motDePasse, String matricule) {
        super(nom, prenom, email, motDePasse, "bibliothecaire");
        this.matricule = matricule;
    }

    public String getMatricule()            { return matricule; }
    public void   setMatricule(String m)    { this.matricule = m; }
    @Override
    public String getRole() {
        return "bibliothecaire";
    }

    @Override
    public String toString() {
        return "Bibliothecaire [matricule=" + matricule + ", nom=" + getNom()
                + ", prenom=" + getPrenom() + "]";
    }
}