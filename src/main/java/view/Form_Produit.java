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

import controller.ProduitController;
import dto.ProduitDTO;

public class Form_Produit extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtIdRecherche;
    private JTextField txtNomRecherche;
    private JTextField txtLibelle;
    private JTextField txtPrix;
    private JTextField txtQtStock;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnChercherId, btnChercherNom, btnNouveau;

    public void effacerText() {
        txtIdRecherche.setText("");
        txtNomRecherche.setText("");
        txtLibelle.setText("");
        txtPrix.setText("");
        txtQtStock.setText("");
    }

    public void activerText() {
        txtLibelle.setEnabled(true);
        txtPrix.setEnabled(true);
        txtQtStock.setEnabled(true);
    }

    public void desactiverText() {
        txtLibelle.setEnabled(false);
        txtPrix.setEnabled(false);
        txtQtStock.setEnabled(false);
    }

    public boolean isInteger(String s) {
        try { Integer.parseInt(s); return true; } catch(NumberFormatException e) { return false; }
    }

    public boolean isFloat(String s) {
        try { Float.parseFloat(s); return true; } catch(NumberFormatException e) { return false; }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Form_Produit frame = new Form_Produit();
                frame.setVisible(true);
            } catch (Exception e) { e.printStackTrace(); }
        });
    }

    public Form_Produit() {
        setResizable(false);
        setTitle("Gestion des Produits");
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
        
        JLabel lblId = new JLabel("Id Produit");
        lblId.setBounds(10, 20, 70, 13);
        panelRecherche.add(lblId);
        
        txtIdRecherche = new JTextField();
        txtIdRecherche.setBounds(80, 17, 96, 19);
        panelRecherche.add(txtIdRecherche);
        
        btnChercherId = new JButton("Chercher ID");
        btnChercherId.setBounds(190, 16, 116, 21);
        panelRecherche.add(btnChercherId);
        
        btnNouveau = new JButton("Nouveau");
        btnNouveau.setBounds(335, 16, 116, 21);
        panelRecherche.add(btnNouveau);

        JLabel lblNomRech = new JLabel("Libellé");
        lblNomRech.setBounds(10, 60, 60, 13);
        panelRecherche.add(lblNomRech);

        txtNomRecherche = new JTextField();
        txtNomRecherche.setBounds(80, 57, 96, 19);
        panelRecherche.add(txtNomRecherche);

        btnChercherNom = new JButton("Chercher Nom");
        btnChercherNom.setBounds(190, 56, 116, 21);
        panelRecherche.add(btnChercherNom);
        
        JPanel panelDetails = new JPanel();
        panelDetails.setBorder(new LineBorder(new Color(0, 0, 0)));
        panelDetails.setBounds(47, 130, 510, 160);
        contentPane.add(panelDetails);
        panelDetails.setLayout(null);
        
        JLabel lblLibelle = new JLabel("Libellé");
        lblLibelle.setBounds(10, 20, 70, 13);
        panelDetails.add(lblLibelle);
        
        txtLibelle = new JTextField();
        txtLibelle.setBounds(110, 17, 304, 19);
        panelDetails.add(txtLibelle);
        txtLibelle.setEnabled(false);
        
        JLabel lblPrix = new JLabel("Prix (DH)");
        lblPrix.setBounds(10, 55, 70, 13);
        panelDetails.add(lblPrix);
        
        txtPrix = new JTextField();
        txtPrix.setBounds(110, 52, 304, 19);
        panelDetails.add(txtPrix);
        txtPrix.setEnabled(false);
        
        JLabel lblQtStock = new JLabel("Qté en stock");
        lblQtStock.setBounds(10, 90, 90, 13);
        panelDetails.add(lblQtStock);
        
        txtQtStock = new JTextField();
        txtQtStock.setBounds(110, 87, 304, 19);
        panelDetails.add(txtQtStock);
        txtQtStock.setEnabled(false);
        
        btnAjouter = new JButton("Ajouter");
        btnAjouter.setBounds(10, 125, 100, 21);
        panelDetails.add(btnAjouter);
        btnAjouter.setEnabled(false);
        
        btnModifier = new JButton("Modifier");
        btnModifier.setBounds(154, 125, 100, 21);
        panelDetails.add(btnModifier);
        btnModifier.setEnabled(false);
        
        btnSupprimer = new JButton("Supprimer");
        btnSupprimer.setBounds(314, 125, 100, 21);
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
            if(isFloat(txtPrix.getText()) && isInteger(txtQtStock.getText()) && !txtLibelle.getText().isEmpty()) {
                ProduitDTO dto = new ProduitDTO();
                dto.setLibelle(txtLibelle.getText());
                dto.setPrix(Float.parseFloat(txtPrix.getText()));
                dto.setQtstock(Integer.parseInt(txtQtStock.getText()));
                new ProduitController().ajouterProduit(dto);
                JOptionPane.showMessageDialog(null, "Produit ajouté !");
                effacerText(); desactiverText(); btnAjouter.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(null, "Saisie invalide !", "Echec", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnChercherId.addActionListener(e -> {
            if(isInteger(txtIdRecherche.getText())) {
                try {
                    ProduitDTO dto = new ProduitController().getProduitDTO(Integer.parseInt(txtIdRecherche.getText()));
                    txtLibelle.setText(dto.getLibelle());
                    txtPrix.setText(String.valueOf(dto.getPrix()));
                    txtQtStock.setText(String.valueOf(dto.getQtstock()));
                    activerText();
                    btnModifier.setEnabled(true); btnSupprimer.setEnabled(true); btnAjouter.setEnabled(false);
                } catch (Exception ex) {
                    effacerText(); desactiverText();
                    btnModifier.setEnabled(false); btnSupprimer.setEnabled(false);
                    JOptionPane.showMessageDialog(null, "Produit introuvable.", "Introuvable", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "ID invalide !", "Echec", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnChercherNom.addActionListener(e -> {
            String libelle = txtNomRecherche.getText().trim();
            if(!libelle.isEmpty()) {
                List<ProduitDTO> resultats = new ProduitController().getProduitDTOName(libelle);
                if(resultats.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Aucun produit trouvé.");
                    effacerText(); desactiverText();
                } else if(resultats.size() == 1) {
                    ProduitDTO dto = resultats.get(0);
                    txtIdRecherche.setText(String.valueOf(dto.getId()));
                    txtLibelle.setText(dto.getLibelle());
                    txtPrix.setText(String.valueOf(dto.getPrix()));
                    txtQtStock.setText(String.valueOf(dto.getQtstock()));
                    activerText();
                    btnModifier.setEnabled(true); btnSupprimer.setEnabled(true); btnAjouter.setEnabled(false);
                } else {
                    ProduitDTO choix = (ProduitDTO) JOptionPane.showInputDialog(null, "Plusieurs produits trouvés :", 
                            "Choix", JOptionPane.QUESTION_MESSAGE, null, resultats.toArray(), resultats.get(0));
                    if(choix != null) {
                        txtIdRecherche.setText(String.valueOf(choix.getId()));
                        txtLibelle.setText(choix.getLibelle());
                        txtPrix.setText(String.valueOf(choix.getPrix()));
                        txtQtStock.setText(String.valueOf(choix.getQtstock()));
                        activerText();
                        btnModifier.setEnabled(true); btnSupprimer.setEnabled(true); btnAjouter.setEnabled(false);
                    }
                }
            }
        });

        btnModifier.addActionListener(e -> {
            if(isFloat(txtPrix.getText()) && isInteger(txtQtStock.getText()) && !txtLibelle.getText().isEmpty()) {
                ProduitDTO dto = new ProduitDTO();
                dto.setLibelle(txtLibelle.getText());
                dto.setPrix(Float.parseFloat(txtPrix.getText()));
                dto.setQtstock(Integer.parseInt(txtQtStock.getText()));
                new ProduitController().modifierProduit(dto, Integer.parseInt(txtIdRecherche.getText()));
                JOptionPane.showMessageDialog(null, "Produit modifié !");
                effacerText(); desactiverText();
                btnModifier.setEnabled(false); btnSupprimer.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(null, "Saisie invalide !", "Echec", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSupprimer.addActionListener(e -> {
            if(JOptionPane.showConfirmDialog(null, "Supprimer ce produit ?", "Attention", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                if(new ProduitController().supprimerProduit(Integer.parseInt(txtIdRecherche.getText()))) {
                    JOptionPane.showMessageDialog(null, "Produit supprimé.");
                    effacerText(); desactiverText();
                    btnModifier.setEnabled(false); btnSupprimer.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Impossible (produit lié à des commandes).", "Echec", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }
}