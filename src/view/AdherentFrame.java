package view;

import dao.DocumentDAO;
import dao.EmpruntDAO;
import dao.AdherentDAO;
import model.Document;
import model.Emprunt;
import model.Adherent;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class AdherentFrame extends JFrame {

    private DocumentDAO documentDAO = new DocumentDAO();
    private EmpruntDAO empruntDAO = new EmpruntDAO();
    private AdherentDAO adherentDAO = new AdherentDAO();

    private Adherent adherentConnecte;

    private JTable tableDocuments, tableRecherche, tableMesEmprunts;
    private DefaultTableModel modelDocuments, modelRecherche, modelMesEmprunts;

    public AdherentFrame(String email) {

        List<Adherent> tous = adherentDAO.getTous();

        for (Adherent a : tous) {
            if (a.getEmail().equals(email)) {
                adherentConnecte = a;
                break;
            }
        }

        setTitle("Gestion de Bibliothèque — Espace Adhérent");
        setSize(860, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComposants();
        chargerToutesLesDonnees();
    }

    private void initComposants() {

        JPanel panelHaut = new JPanel(new BorderLayout());

        panelHaut.setBackground(new Color(34, 139, 34));
        panelHaut.setPreferredSize(new Dimension(860, 50));

        String nomAffiche = adherentConnecte != null
                ? adherentConnecte.getPrenom() + " " + adherentConnecte.getNom()
                : "Adhérent";

        JLabel lblTitre = new JLabel(
                "  👤 Espace Adhérent — " + nomAffiche,
                SwingConstants.LEFT
        );

        lblTitre.setFont(new Font("Arial", Font.BOLD, 15));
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

        onglets.addTab("📚 Tous les documents", creerOngletDocuments());
        onglets.addTab("🔍 Rechercher", creerOngletRecherche());
        onglets.addTab("📋 Mes emprunts", creerOngletMesEmprunts());

        add(panelHaut, BorderLayout.NORTH);
        add(onglets, BorderLayout.CENTER);
    }

    private JPanel creerOngletDocuments() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colonnes = {
                "ID",
                "Titre",
                "Auteur",
                "Type",
                "Disponible"
        };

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

        JButton btnEmprunter = creerBouton(
                "📤 Emprunter",
                new Color(34, 139, 34)
        );

        JButton btnActualiser = creerBouton(
                "🔄 Actualiser",
                new Color(70, 130, 180)
        );

        panelBoutons.add(btnEmprunter);
        panelBoutons.add(btnActualiser);

        panel.add(panelBoutons, BorderLayout.SOUTH);

        btnEmprunter.addActionListener(
                e -> emprunterDocument(tableDocuments, modelDocuments)
        );

        btnActualiser.addActionListener(e -> chargerDocuments());

        return panel;
    }

    private JPanel creerOngletRecherche() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelRecherche = new JPanel(new BorderLayout(8, 0));

        JTextField txtRecherche = new JTextField();

        txtRecherche.setFont(new Font("Arial", Font.PLAIN, 13));

        txtRecherche.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(180, 180, 200),
                                1
                        ),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                )
        );

        JButton btnChercher = creerBouton(
                "🔍 Chercher",
                new Color(50, 50, 180)
        );

        panelRecherche.add(txtRecherche, BorderLayout.CENTER);
        panelRecherche.add(btnChercher, BorderLayout.EAST);

        panel.add(panelRecherche, BorderLayout.NORTH);

        String[] colonnes = {
                "ID",
                "Titre",
                "Auteur",
                "Type",
                "Disponible"
        };

        modelRecherche = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tableRecherche = new JTable(modelRecherche);

        tableRecherche.setRowHeight(25);
        tableRecherche.getColumnModel().getColumn(0).setMaxWidth(50);

        panel.add(new JScrollPane(tableRecherche), BorderLayout.CENTER);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JButton btnEmprunter = creerBouton(
                "📤 Emprunter",
                new Color(34, 139, 34)
        );

        panelBoutons.add(btnEmprunter);

        panel.add(panelBoutons, BorderLayout.SOUTH);

        btnChercher.addActionListener(e -> {

            String motCle = txtRecherche.getText().trim();

            if (motCle.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Entrez un mot-clé."
                );
                return;
            }

            modelRecherche.setRowCount(0);

            List<Document> resultats = documentDAO.rechercher(motCle);

            if (resultats.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Aucun document trouvé."
                );

            } else {

                for (Document d : resultats) {

                    modelRecherche.addRow(new Object[]{
                            d.getId(),
                            d.getTitre(),
                            d.getAuteur(),
                            d.getType(),
                            d.isDisponible() ? "✅ Oui" : "❌ Non"
                    });
                }
            }
        });

        txtRecherche.addActionListener(e -> btnChercher.doClick());

        btnEmprunter.addActionListener(
                e -> emprunterDocument(tableRecherche, modelRecherche)
        );

        return panel;
    }

    private JPanel creerOngletMesEmprunts() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colonnes = {
                "ID emprunt",
                "Document ID",
                "Date emprunt",
                "Date retour prévue",
                "Statut"
        };

        modelMesEmprunts = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tableMesEmprunts = new JTable(modelMesEmprunts);

        tableMesEmprunts.setRowHeight(25);
        tableMesEmprunts.getColumnModel().getColumn(0).setMaxWidth(80);

        panel.add(new JScrollPane(tableMesEmprunts), BorderLayout.CENTER);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JButton btnActualiser = creerBouton(
                "🔄 Actualiser",
                new Color(70, 130, 180)
        );

        panelBoutons.add(btnActualiser);

        panel.add(panelBoutons, BorderLayout.SOUTH);

        btnActualiser.addActionListener(e -> chargerMesEmprunts());

        return panel;
    }

    private void chargerToutesLesDonnees() {
        chargerDocuments();
        chargerMesEmprunts();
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

    private void chargerMesEmprunts() {

        modelMesEmprunts.setRowCount(0);

        if (adherentConnecte == null) {
            return;
        }

        for (Emprunt e : empruntDAO.getParAdherent(adherentConnecte.getId())) {

            modelMesEmprunts.addRow(new Object[]{
                    e.getId(),
                    e.getDocumentId(),
                    e.getDateEmprunt(),
                    e.getDateRetourPrevue(),
                    e.getStatut()
            });
        }
    }

    private void emprunterDocument(
            JTable table,
            DefaultTableModel model
    ) {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Sélectionnez un document."
            );

            return;
        }

        int documentId = (int) model.getValueAt(row, 0);

        String disponible = (String) model.getValueAt(row, 4);

        if (disponible.equals("❌ Non")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ce document n'est pas disponible."
            );

            return;
        }

        if (adherentConnecte == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erreur : adhérent non identifié."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Emprunter \"" + model.getValueAt(row, 1)
                        + "\" ?\nRetour prévu dans 14 jours.",
                "Confirmer l'emprunt",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            Date auj = new Date();

            Date retour = new Date(
                    auj.getTime() + 14L * 24 * 60 * 60 * 1000
            );

            Emprunt emp = new Emprunt(
                    auj,
                    retour,
                    "en_cours",
                    adherentConnecte.getId(),
                    documentId
            );

            if (empruntDAO.ajouter(emp)) {

                chargerDocuments();
                chargerMesEmprunts();

                JOptionPane.showMessageDialog(
                        this,
                        "Emprunt enregistré ! Bon retour avant 14 jours 📅"
                );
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

        btn.setPreferredSize(new Dimension(170, 32));

        return btn;
    }
}