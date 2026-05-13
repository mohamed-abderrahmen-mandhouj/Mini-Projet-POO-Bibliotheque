package model;

import java.util.Date;

public class Adherent extends Utilisateur {
    private String numAdherent;
    private Date   dateInscription;
    public Adherent(int id, String nom, String prenom, String email, String motDePasse, String numAdherent, Date dateInscription) {
        super(id, nom, prenom, email, motDePasse, "adherent");
        this.numAdherent      = numAdherent;
        this.dateInscription  = dateInscription;
    }
    public Adherent(String nom, String prenom, String email, String motDePasse, String numAdherent, Date dateInscription) {
        super(nom, prenom, email, motDePasse, "adherent");
        this.numAdherent      = numAdherent;
        this.dateInscription  = dateInscription;
    }
    public String getNumAdherent()                      { return numAdherent; }
    public void   setNumAdherent(String numAdherent)    { this.numAdherent = numAdherent; }

    public Date   getDateInscription()                  { return dateInscription; }
    public void   setDateInscription(Date d)            { this.dateInscription = d; }
    @Override
    public String getRole() {
        return "adherent";
    }
    @Override
    public String toString() {
        return "Adherent [numAdherent=" + numAdherent + ", nom=" + getNom()
                + ", prenom=" + getPrenom() + ", dateInscription=" + dateInscription + "]";
    }
}