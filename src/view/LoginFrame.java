package view;

import dao.AdherentDAO;
import dao.BibliothecaireDAO;
import model.Adherent;
import model.Bibliothecaire;
import util.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginFrame extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtMotDePasse;
    private JButton btnConnexion;
    private JLabel lblMessage;

    public LoginFrame() {
        setTitle("Gestion de Bibliothèque — Connexion");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initComposants();
    }

    private void initComposants() {

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 250));

        JLabel lblTitre = new JLabel("📚 Bibliothèque", SwingConstants.CENTER);
        lblTitre.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitre.setForeground(new Color(50, 50, 120));
        lblTitre.setBounds(0, 25, 420, 35);
        panel.add(lblTitre);

        JLabel lblSousTitre = new JLabel("Connectez-vous pour continuer", SwingConstants.CENTER);
        lblSousTitre.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSousTitre.setForeground(Color.GRAY);
        lblSousTitre.setBounds(0, 60, 420, 20);
        panel.add(lblSousTitre);

        JLabel lblEmail = new JLabel("Email :");
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        lblEmail.setBounds(60, 100, 100, 25);
        panel.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(60, 125, 300, 35);
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panel.add(txtEmail);

        JLabel lblMdp = new JLabel("Mot de passe :");
        lblMdp.setFont(new Font("Arial", Font.PLAIN, 13));
        lblMdp.setBounds(60, 170, 150, 25);
        panel.add(lblMdp);

        txtMotDePasse = new JPasswordField();
        txtMotDePasse.setBounds(60, 195, 300, 35);
        txtMotDePasse.setFont(new Font("Arial", Font.PLAIN, 13));
        txtMotDePasse.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panel.add(txtMotDePasse);

        btnConnexion = new JButton("Se connecter");
        btnConnexion.setBounds(60, 245, 300, 38);
        btnConnexion.setFont(new Font("Arial", Font.BOLD, 13));
        btnConnexion.setBackground(new Color(50, 50, 180));
        btnConnexion.setForeground(Color.WHITE);
        btnConnexion.setFocusPainted(false);
        btnConnexion.setBorderPainted(false);
        btnConnexion.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(btnConnexion);

        lblMessage = new JLabel("", SwingConstants.CENTER);
        lblMessage.setFont(new Font("Arial", Font.PLAIN, 12));
        lblMessage.setForeground(Color.RED);
        lblMessage.setBounds(0, 290, 420, 20);
        panel.add(lblMessage);

        btnConnexion.addActionListener(e -> seConnecter());

        txtMotDePasse.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    seConnecter();
                }
            }
        });

        add(panel);
    }

    private void seConnecter() {

        String email = txtEmail.getText().trim();
        String motDePasse = new String(txtMotDePasse.getPassword()).trim();

        if (email.isEmpty() || motDePasse.isEmpty()) {
            lblMessage.setText("Veuillez remplir tous les champs.");
            return;
        }

        Connection conn = DBConnection.getConnection();

        String sql = "SELECT type FROM utilisateur WHERE email=? AND mot_passe=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, motDePasse);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String type = rs.getString("type");

                if (type.equals("bibliothecaire")) {

                    new BibliothecaireFrame().setVisible(true);
                    this.dispose();

                } else {

                    new AdherentFrame(email).setVisible(true);
                    this.dispose();
                }

            } else {

                lblMessage.setText("Email ou mot de passe incorrect.");
                txtMotDePasse.setText("");
            }

        } catch (SQLException e) {

            lblMessage.setText("Erreur de connexion à la base de données.");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}