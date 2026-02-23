package view;

import java.awt.Color;
import java.awt.EventQueue;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import controller.ClientController;
import dto.ClientDTO;
import exception.ClientNotFoundException;

public class Form_Client extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtNomClient;
    private JTextField txtCapital;
    private JTextField txtAdresse;
    private JTextField txtIdRecherche;
    private JTextField txtNomRecherche;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnChercherId, btnChercherNom, btnNouveau;

    public void effacerText() {
        txtIdRecherche.setText("");
        txtNomRecherche.setText("");
        txtNomClient.setText("");
        txtCapital.setText("");
        txtAdresse.setText("");
    }

    public void activerText() {
        txtNomClient.setEnabled(true);
        txtCapital.setEnabled(true);
        txtAdresse.setEnabled(true);
    }

    public void desactiverText() {
        txtNomClient.setEnabled(false);
        txtCapital.setEnabled(false);
        txtAdresse.setEnabled(false);
    }

    public boolean isInteger(String s) {
        try { Integer.parseInt(s); return true; } catch(NumberFormatException e) { return false; }
    }

    public boolean isDouble(String s) {
        try { Double.parseDouble(s); return true; } catch(NumberFormatException e) { return false; }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Form_Client frame = new Form_Client();
                frame.setVisible(true);
            } catch (Exception e) { e.printStackTrace(); }
        });
    }

    public Form_Client() {
        setResizable(false);
        setTitle("Gestion des clients");
        setBounds(100, 100, 610, 450);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JPanel panelRecherche = new JPanel();
        panelRecherche.setBorder(new LineBorder(new Color(0, 0, 0)));
        panelRecherche.setBounds(47, 10, 510, 100);
        contentPane.add(panelRecherche);
        panelRecherche.setLayout(null);
        
        JLabel lblId = new JLabel("Id");
        lblId.setBounds(20, 20, 25, 13);
        panelRecherche.add(lblId);
        
        txtIdRecherche = new JTextField();
        txtIdRecherche.setBounds(55, 17, 96, 19);
        panelRecherche.add(txtIdRecherche);
        
        btnChercherId = new JButton("Chercher ID");
        btnChercherId.setBounds(181, 16, 116, 21);
        panelRecherche.add(btnChercherId);
        
        btnNouveau = new JButton("Nouveau");
        btnNouveau.setBounds(335, 16, 116, 21);
        panelRecherche.add(btnNouveau);

        JLabel lblNomRech = new JLabel("Nom");
        lblNomRech.setBounds(20, 60, 35, 13);
        panelRecherche.add(lblNomRech);

        txtNomRecherche = new JTextField();
        txtNomRecherche.setBounds(55, 57, 96, 19);
        panelRecherche.add(txtNomRecherche);

        btnChercherNom = new JButton("Chercher Nom");
        btnChercherNom.setBounds(181, 56, 116, 21);
        panelRecherche.add(btnChercherNom);
        
        JPanel panelDetails = new JPanel();
        panelDetails.setBorder(new LineBorder(new Color(0, 0, 0)));
        panelDetails.setBounds(47, 130, 510, 160);
        contentPane.add(panelDetails);
        panelDetails.setLayout(null);
        
        JLabel lblNom = new JLabel("Nom");
        lblNom.setBounds(10, 15, 45, 13);
        panelDetails.add(lblNom);
        
        txtNomClient = new JTextField();
        txtNomClient.setBounds(86, 12, 328, 19);
        panelDetails.add(txtNomClient);
        txtNomClient.setEnabled(false);
        
        JLabel lblCapital = new JLabel("Capital");
        lblCapital.setBounds(10, 45, 45, 13);
        panelDetails.add(lblCapital);
        
        txtCapital = new JTextField();
        txtCapital.setBounds(86, 42, 328, 19);
        panelDetails.add(txtCapital);
        txtCapital.setEnabled(false);
        
        JLabel lblAdresse = new JLabel("Adresse");
        lblAdresse.setBounds(10, 75, 73, 13);
        panelDetails.add(lblAdresse);
        
        txtAdresse = new JTextField();
        txtAdresse.setBounds(86, 72, 328, 19);
        panelDetails.add(txtAdresse);
        txtAdresse.setEnabled(false);
        
        btnAjouter = new JButton("Ajouter");
        btnAjouter.setBounds(10, 120, 85, 21);
        panelDetails.add(btnAjouter);
        btnAjouter.setEnabled(false);
        
        btnModifier = new JButton("Modifier");
        btnModifier.setBounds(154, 120, 105, 21);
        panelDetails.add(btnModifier);
        btnModifier.setEnabled(false);
        
        btnSupprimer = new JButton("Supprimer");
        btnSupprimer.setBounds(336, 120, 94, 21);
        panelDetails.add(btnSupprimer);
        btnSupprimer.setEnabled(false);

        // --- EVENEMENTS ---
        
        btnNouveau.addActionListener(e -> {
            activerText();
            effacerText();
            btnAjouter.setEnabled(true);
            btnModifier.setEnabled(false);
            btnSupprimer.setEnabled(false);
        });

        btnAjouter.addActionListener(e -> {
            if(isDouble(txtCapital.getText())) {
                new ClientController().ajouterClient(new ClientDTO(txtNomClient.getText(), Double.valueOf(txtCapital.getText()), txtAdresse.getText()));
                JOptionPane.showMessageDialog(null, "Client ajouté...", "Succès", JOptionPane.INFORMATION_MESSAGE);
                effacerText();
                desactiverText();
                btnAjouter.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(null, "Capital invalide", "Echec", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnChercherId.addActionListener(e -> {
            if(isInteger(txtIdRecherche.getText())) {
                try {
                    ClientDTO dto = new ClientController().getClientDTO(Integer.valueOf(txtIdRecherche.getText()));
                    txtNomClient.setText(dto.getNom());
                    txtCapital.setText(String.valueOf(dto.getCapital()));
                    txtAdresse.setText(dto.getAdresse());
                    activerText();
                    btnAjouter.setEnabled(false);
                    btnModifier.setEnabled(true);
                    btnSupprimer.setEnabled(true);
                } catch(ClientNotFoundException ex) {
                    effacerText(); desactiverText();
                    btnModifier.setEnabled(false); btnSupprimer.setEnabled(false);
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Echec", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "ID invalide!", "Echec", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnChercherNom.addActionListener(e -> {
            String nom = txtNomRecherche.getText().trim();
            if(!nom.isEmpty()) {
                List<ClientDTO> resultats = new ClientController().getClientDTOName(nom);
                if(resultats.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Aucun client trouvé.", "Introuvable", JOptionPane.WARNING_MESSAGE);
                    effacerText(); desactiverText();
                } else if(resultats.size() == 1) {
                    ClientDTO dto = resultats.get(0);
                    txtIdRecherche.setText(String.valueOf(dto.getId()));
                    txtNomClient.setText(dto.getNom());
                    txtCapital.setText(String.valueOf(dto.getCapital()));
                    txtAdresse.setText(dto.getAdresse());
                    activerText();
                    btnModifier.setEnabled(true); btnSupprimer.setEnabled(true); btnAjouter.setEnabled(false);
                } else {
                    ClientDTO choix = (ClientDTO) JOptionPane.showInputDialog(null, "Plusieurs clients trouvés :", 
                            "Choix", JOptionPane.QUESTION_MESSAGE, null, resultats.toArray(), resultats.get(0));
                    if(choix != null) {
                        txtIdRecherche.setText(String.valueOf(choix.getId()));
                        txtNomClient.setText(choix.getNom());
                        txtCapital.setText(String.valueOf(choix.getCapital()));
                        txtAdresse.setText(choix.getAdresse());
                        activerText();
                        btnModifier.setEnabled(true); btnSupprimer.setEnabled(true); btnAjouter.setEnabled(false);
                    }
                }
            }
        });

        btnModifier.addActionListener(e -> {
            if(isDouble(txtCapital.getText())) {
                new ClientController().modifierClient(new ClientDTO(txtNomClient.getText(), Double.valueOf(txtCapital.getText()), txtAdresse.getText()), Integer.valueOf(txtIdRecherche.getText()));
                JOptionPane.showMessageDialog(null, "Client modifié...", "Succès", JOptionPane.INFORMATION_MESSAGE);
                effacerText(); desactiverText();
                btnModifier.setEnabled(false); btnSupprimer.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(null, "Capital invalide", "Echec", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSupprimer.addActionListener(e -> {
            if(JOptionPane.showConfirmDialog(null, "Supprimer ce client ?", "Attention", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                if(new ClientController().supprimerClient(Integer.valueOf(txtIdRecherche.getText()))) {
                    JOptionPane.showMessageDialog(null, "Client supprimé.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    effacerText(); desactiverText();
                    btnModifier.setEnabled(false); btnSupprimer.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Impossible (client lié à des commandes).", "Echec", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }
}