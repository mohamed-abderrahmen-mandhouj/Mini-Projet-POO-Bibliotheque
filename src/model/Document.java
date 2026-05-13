package model;

public class Document {
    private int     id;
    private String  titre;
    private String  auteur;
    private String  type;
    private boolean disponible;

    public Document(int id, String titre, String auteur, String type, boolean disponible) {
        this.id         = id;
        this.titre      = titre;
        this.auteur     = auteur;
        this.type       = type;
        this.disponible = disponible;
    }
    public Document(String titre, String auteur, String type, boolean disponible) {
        this.titre      = titre;
        this.auteur     = auteur;
        this.type       = type;
        this.disponible = disponible;
    }
    public int     getId()          { return id; }
    public String  getTitre()       { return titre; }
    public String  getAuteur()      { return auteur; }
    public String  getType()        { return type; }
    public boolean isDisponible()   { return disponible; }
    public void setId(int id)                   { this.id         = id; }
    public void setTitre(String titre)          { this.titre      = titre; }
    public void setAuteur(String auteur)        { this.auteur     = auteur; }
    public void setType(String type)            { this.type       = type; }
    public void setDisponible(boolean dispo)    { this.disponible = dispo; }

    @Override
    public String toString() {
        return "Document [id=" + id + ", titre=" + titre + ", auteur=" + auteur
                + ", type=" + type + ", disponible=" + disponible + "]";
    }
}