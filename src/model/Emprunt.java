package model;

import java.util.Date;

public class Emprunt {

    private int     id;
    private Date    dateEmprunt;
    private Date    dateRetourPrevue;
    private Date    dateRetourEffective;
    private String  statut;
    private int     adherentId;
    private int     documentId;
    public Emprunt(int id, Date dateEmprunt, Date dateRetourPrevue,
                   Date dateRetourEffective, String statut,
                   int adherentId, int documentId) {
        this.id                   = id;
        this.dateEmprunt          = dateEmprunt;
        this.dateRetourPrevue     = dateRetourPrevue;
        this.dateRetourEffective  = dateRetourEffective;
        this.statut               = statut;
        this.adherentId           = adherentId;
        this.documentId           = documentId;
    }

    public Emprunt(Date dateEmprunt, Date dateRetourPrevue, String statut,
                   int adherentId, int documentId) {
        this.dateEmprunt      = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
        this.statut           = statut;
        this.adherentId       = adherentId;
        this.documentId       = documentId;
    }

    public int    getId()                   { return id; }
    public Date   getDateEmprunt()          { return dateEmprunt; }
    public Date   getDateRetourPrevue()     { return dateRetourPrevue; }
    public Date   getDateRetourEffective()  { return dateRetourEffective; }
    public String getStatut()              { return statut; }
    public int    getAdherentId()          { return adherentId; }
    public int    getDocumentId()          { return documentId; }

    public void setId(int id)                               { this.id                  = id; }
    public void setDateEmprunt(Date d)                      { this.dateEmprunt         = d; }
    public void setDateRetourPrevue(Date d)                 { this.dateRetourPrevue    = d; }
    public void setDateRetourEffective(Date d)              { this.dateRetourEffective = d; }
    public void setStatut(String statut)                    { this.statut              = statut; }
    public void setAdherentId(int adherentId)               { this.adherentId          = adherentId; }
    public void setDocumentId(int documentId)               { this.documentId          = documentId; }

    @Override
    public String toString() {
        return "Emprunt [id=" + id + ", dateEmprunt=" + dateEmprunt
                + ", dateRetourPrevue=" + dateRetourPrevue
                + ", statut=" + statut
                + ", adherentId=" + adherentId
                + ", documentId=" + documentId + "]";
    }
}