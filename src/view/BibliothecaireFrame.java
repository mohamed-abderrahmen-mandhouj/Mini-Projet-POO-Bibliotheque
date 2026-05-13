package view;

import dao.AdherentDAO;
import dao.DocumentDAO;
import dao.EmpruntDAO;
import model.Adherent;
import model.Document;
import model.Emprunt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.util.List;

public class BibliothecaireFrame extends JFrame {

    private DocumentDAO documentDAO = new DocumentDAO();
    private AdherentDAO adherentDAO = new AdherentDAO();
    private EmpruntDAO empruntDAO = new EmpruntDAO();

    private JTable tableDocuments, tableAdherents, tableEmprunts, tableRetours;
    private DefaultTableModel modelDocuments, modelAdherents, modelEmprunts, modelRetours;

    public BibliothecaireFrame() {
        setTitle("Gestion de Bibliothèque — Espace Bibliothécaire");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComposants();
        chargerToutesLesDonnees();
    }

    private void initComposants() {

        JPanel panelHaut = new JPanel(new BorderLayout());
        panelHaut.setBackground(new Color(50, 50, 180));
        panelHaut.setPreferredSize(new Dimension(900, 50));

        JLabel lblTitre = new JLabel("  📚 Espace Bibliothécaire", SwingConstants.LEFT);
        lblTitre.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitre.setForeground(Color.WHITE);
        panelHaut.add(lblTitre, BorderLayout.WEST);

        JButton btnDeconnexion = new JButton("Déconnexion  ⬅");
        btnDeconnexion.setBackground(new Color(200, 50, 50));
        btnDeconnexion.setForeground(Color.WHITE);
        btnDeconnexion.setFocusPainted(false);
        btnDeconnexion.setBorderPainted(false);
        btnDeconnexion.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDeconnexion.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            this.dispose();
        });
        panelHaut.add(btnDeconnexion, BorderLayout.EAST);

        JTabbedPane onglets = new JTabbedPane();
        onglets.setFont(new Font("Arial", Font.PLAIN, 13));
        onglets.addTab("📄 Documents", creerOngletDocuments());
        onglets.addTab("👤 Adhérents", creerOngletAdherents());
        onglets.addTab("📤 Prêts", creerOngletPrets());
        onglets.addTab("📥 Retours", creerOngletRetours());

        add(panelHaut, BorderLayout.NORTH);
        add(onglets, BorderLayout.CENTER);
    }

    private JPanel creerOngletDocuments() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colonnes = {"ID", "Titre", "Auteur", "Type", "Disponible"};

        modelDocuments = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tableDocuments = new JTable(modelDocuments);
        tableDocuments.setRowHeight(25);
        tableDocuments.getColumnModel().getColumn(0).setMaxWidth(50);

        panel.add(new JScrollPane(tableDocuments), BorderLayout.CENTER);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JButton btnAjouter = creerBouton("➕ Ajouter", new Color(34, 139, 34));
        JButton btnModifier = creerBouton("✏️ Modifier", new Color(255, 140, 0));
        JButton btnSupprimer = creerBouton("🗑 Supprimer", new Color(200, 50, 50));
        JButton btnActualiser = creerBouton("🔄 Actualiser", new Color(70, 130, 180));

        panelBoutons.add(btnAjouter);
        panelBoutons.add(btnModifier);
        panelBoutons.add(btnSupprimer);
        panelBoutons.add(btnActualiser);

        panel.add(panelBoutons, BorderLayout.SOUTH);

        btnAjouter.addActionListener(e -> ajouterDocument());
        btnModifier.addActionListener(e -> modifierDocument());
        btnSupprimer.addActionListener(e -> supprimerDocument());
        btnActualiser.addActionListener(e -> chargerDocuments());

        return panel;
    }

    private JPanel creerOngletAdherents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colonnes = {
            "ID", "Numéro", "Nom", "Prénom", "Email", "Date inscription"
        };

        modelAdherents = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tableAdherents = new JTable(modelAdherents);
        tableAdherents.setRowHeight(25);
        tableAdherents.getColumnModel().getColumn(0).setMaxWidth(50);

        panel.add(new JScrollPane(tableAdherents), BorderLayout.CENTER);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JButton btnAjouter = creerBouton("➕ Ajouter", new Color(34, 139, 34));
        JButton btnSupprimer = creerBouton("🗑 Supprimer", new Color(200, 50, 50));
        JButton btnActualiser = creerBouton("🔄 Actualiser", new Color(70, 130, 180));

        panelBoutons.add(btnAjouter);
        panelBoutons.add(btnSupprimer);
        panelBoutons.add(btnActualiser);

        panel.add(panelBoutons, BorderLayout.SOUTH);

        btnAjouter.addActionListener(e -> ajouterAdherent());
        btnSupprimer.addActionListener(e -> supprimerAdherent());
        btnActualiser.addActionListener(e -> chargerAdherents());

        return panel;
    }

    private JPanel creerOngletPrets() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colonnes = {
            "ID", "Adhérent ID", "Document ID",
            "Date emprunt", "Date retour prévue", "Statut"
        };

        modelEmprunts = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tableEmprunts = new JTable(modelEmprunts);
        tableEmprunts.setRowHeight(25);
        tableEmprunts.getColumnModel().getColumn(0).setMaxWidth(50);

        panel.add(new JScrollPane(tableEmprunts), BorderLayout.CENTER);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JButton btnNouveauPret = creerBouton("➕ Nouveau prêt", new Color(34, 139, 34));
        JButton btnActualiser = creerBouton("🔄 Actualiser", new Color(70, 130, 180));

        panelBoutons.add(btnNouveauPret);
        panelBoutons.add(btnActualiser);

        panel.add(panelBoutons, BorderLayout.SOUTH);

        btnNouveauPret.addActionListener(e -> nouveauPret());
        btnActualiser.addActionListener(e -> chargerEmprunts());

        return panel;
    }

    private JPanel creerOngletRetours() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colonnes = {
            "ID", "Adhérent ID", "Document ID",
            "Date emprunt", "Date retour prévue", "Statut"
        };

        modelRetours = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tableRetours = new JTable(modelRetours);
        tableRetours.setRowHeight(25);
        tableRetours.getColumnModel().getColumn(0).setMaxWidth(50);

        panel.add(new JScrollPane(tableRetours), BorderLayout.CENTER);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JButton btnRetour = creerBouton("📥 Enregistrer retour", new Color(34, 139, 34));
        JButton btnActualiser = creerBouton("🔄 Actualiser", new Color(70, 130, 180));

        panelBoutons.add(btnRetour);
        panelBoutons.add(btnActualiser);

        panel.add(panelBoutons, BorderLayout.SOUTH);

        btnRetour.addActionListener(e -> enregistrerRetour());
        btnActualiser.addActionListener(e -> chargerRetours());

        return panel;
    }

    private void chargerToutesLesDonnees() {
        chargerDocuments();
        chargerAdherents();
        chargerEmprunts();
        chargerRetours();
    }

    private void chargerDocuments() {
        modelDocuments.setRowCount(0);

        for (Document d : documentDAO.getTous()) {
            modelDocuments.addRow(new Object[]{
                d.getId(),
                d.getTitre(),
                d.getAuteur(),
                d.getType(),
                d.isDisponible() ? "✅ Oui" : "❌ Non"
            });
        }
    }

    private void chargerAdherents() {
        modelAdherents.setRowCount(0);

        for (Adherent a : adherentDAO.getTous()) {
            modelAdherents.addRow(new Object[]{
                a.getId(),
                a.getNumAdherent(),
                a.getNom(),
                a.getPrenom(),
                a.getEmail(),
                a.getDateInscription()
            });
        }
    }

    private void chargerEmprunts() {
        modelEmprunts.setRowCount(0);

        for (Emprunt e : empruntDAO.getTous()) {
            modelEmprunts.addRow(new Object[]{
                e.getId(),
                e.getAdherentId(),
                e.getDocumentId(),
                e.getDateEmprunt(),
                e.getDateRetourPrevue(),
                e.getStatut()
            });
        }
    }

    private void chargerRetours() {
        modelRetours.setRowCount(0);

        for (Emprunt e : empruntDAO.getTous()) {
            if (e.getStatut().equals("en_cours") ||
                e.getStatut().equals("en_retard")) {

                modelRetours.addRow(new Object[]{
                    e.getId(),
                    e.getAdherentId(),
                    e.getDocumentId(),
                    e.getDateEmprunt(),
                    e.getDateRetourPrevue(),
                    e.getStatut()
                });
            }
        }
    }

    private void ajouterDocument() {
        JTextField titre = new JTextField();
        JTextField auteur = new JTextField();

        String[] types = {"livre", "revue", "magazine", "these"};

        JComboBox<String> type = new JComboBox<>(types);

        Object[] fields = {
            "Titre :", titre,
            "Auteur :", auteur,
            "Type :", type
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Ajouter un document",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            Document doc = new Document(
                titre.getText(),
                auteur.getText(),
                (String) type.getSelectedItem(),
                true
            );

            if (documentDAO.ajouter(doc)) {
                chargerDocuments();
                JOptionPane.showMessageDialog(this, "Document ajouté avec succès !");
            }
        }
    }

    private void modifierDocument() {
        int row = tableDocuments.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un document.");
            return;
        }

        int id = (int) modelDocuments.getValueAt(row, 0);

        JTextField titre = new JTextField(
            (String) modelDocuments.getValueAt(row, 1)
        );

        JTextField auteur = new JTextField(
            (String) modelDocuments.getValueAt(row, 2)
        );

        String[] types = {"livre", "revue", "magazine", "these"};

        JComboBox<String> type = new JComboBox<>(types);

        type.setSelectedItem(modelDocuments.getValueAt(row, 3));

        Object[] fields = {
            "Titre :", titre,
            "Auteur :", auteur,
            "Type :", type
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Modifier le document",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            Document doc = new Document(
                id,
                titre.getText(),
                auteur.getText(),
                (String) type.getSelectedItem(),
                true
            );

            if (documentDAO.modifier(doc)) {
                chargerDocuments();
                JOptionPane.showMessageDialog(this, "Document modifié !");
            }
        }
    }

    private void supprimerDocument() {
        int row = tableDocuments.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un document.");
            return;
        }

        int id = (int) modelDocuments.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Confirmer la suppression ?",
            "Supprimer",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (documentDAO.supprimer(id)) {
                chargerDocuments();
                JOptionPane.showMessageDialog(this, "Document supprimé !");
            }
        }
    }

    private void ajouterAdherent() {
        JTextField nom = new JTextField();
        JTextField prenom = new JTextField();
        JTextField email = new JTextField();
        JTextField mdp = new JTextField();
        JTextField numAdh = new JTextField();

        Object[] fields = {
            "Nom :", nom,
            "Prénom :", prenom,
            "Email :", email,
            "Mot de passe :", mdp,
            "Numéro adhérent :", numAdh
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Ajouter un adhérent",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            Adherent a = new Adherent(
                nom.getText(),
                prenom.getText(),
                email.getText(),
                mdp.getText(),
                numAdh.getText(),
                new Date()
            );

            if (adherentDAO.ajouter(a)) {
                chargerAdherents();
                JOptionPane.showMessageDialog(this, "Adhérent ajouté !");
            }
        }
    }

    private void supprimerAdherent() {
        int row = tableAdherents.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un adhérent.");
            return;
        }

        int id = (int) modelAdherents.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Confirmer la suppression ?",
            "Supprimer",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (adherentDAO.supprimer(id)) {
                chargerAdherents();
                JOptionPane.showMessageDialog(this, "Adhérent supprimé !");
            }
        }
    }

    private void nouveauPret() {
        JTextField adherentId = new JTextField();
        JTextField documentId = new JTextField();

        Object[] fields = {
            "ID Adhérent :", adherentId,
            "ID Document :", documentId
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Nouveau prêt",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {

                Date auj = new Date();

                Date retour = new Date(
                    auj.getTime() + 14L * 24 * 60 * 60 * 1000
                );

                Emprunt emp = new Emprunt(
                    auj,
                    retour,
                    "en_cours",
                    Integer.parseInt(adherentId.getText()),
                    Integer.parseInt(documentId.getText())
                );

                if (empruntDAO.ajouter(emp)) {
                    chargerEmprunts();
                    chargerDocuments();

                    JOptionPane.showMessageDialog(
                        this,
                        "Prêt enregistré ! Retour prévu dans 14 jours."
                    );
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID invalide.");
            }
        }
    }

    private void enregistrerRetour() {
        int row = tableRetours.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un emprunt.");
            return;
        }

        int empruntId = (int) modelRetours.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Confirmer le retour du document (emprunt #" + empruntId + ") ?",
            "Retour",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (empruntDAO.retourner(empruntId)) {
                chargerRetours();
                chargerDocuments();
                JOptionPane.showMessageDialog(this, "Retour enregistré !");
            }
        }
    }

    private JButton creerBouton(String texte, Color couleur) {

        JButton btn = new JButton(texte);

        btn.setBackground(couleur);
        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);
        btn.setBorderPainted(false);

        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setFont(new Font("Arial", Font.BOLD, 12));

        btn.setPreferredSize(new Dimension(160, 32));

        return btn;
    }
}