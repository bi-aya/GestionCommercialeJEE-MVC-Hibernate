package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.border.LineBorder;

import controller.ClientController;
import controller.CommandeController;
import controller.Ligne_commandeController;
import controller.ProduitController;
import dto.ClientDTO;
import dto.ProduitDTO;
import dto.Ligne_CommandeDTO;
import exception.ClientNotFoundException;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.*;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class Form_Commande extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField_1;
    private JTextField textField_2;
    private JTextField textField_3;
    private JTextField textField_4;
    private JTextField textField_5;
    private JTextField textField_6;
    private JTextField textField_7;
    
    private JComboBox<Object> comboBox; 
    private JTable table_1;
    private JTextField textField_8;
    private javax.swing.JSpinner spinnerDate;

    private void remplircombo() {
        comboBox.removeAllItems();
        comboBox.addItem("Sélectionner un produit");
        for (ProduitDTO p : new ProduitController().getAllProduit()) {
            comboBox.addItem(p);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Form_Commande frame = new Form_Commande();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Form_Commande() {
        setResizable(true);
        setTitle("Gestion de Commandes");
        setBounds(100, 100, 780, 600);
        setMinimumSize(new Dimension(780, 600));

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                new CommandeController().createCommande();
                remplircombo();
            }
        });

     // =========================================================
        // MENU
        // =========================================================
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        
        // menu principal
        JMenu mnOptions = new JMenu("Options");
        menuBar.add(mnOptions);
        
        // sous-menu
        JMenuItem mntmHistorique = new JMenuItem("Historique des commandes");
        mnOptions.add(mntmHistorique);
        
        mntmHistorique.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Form_Historique_Commandes().setVisible(true);
            }
        });
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        // UTILISATION DU BORDER LAYOUT pour le redimensionnement automatique
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(10, 10));

        // =========================================================
        // PANNEAU HAUT (Formulaires) 
        // =========================================================
        JPanel topPanel = new JPanel();
        topPanel.setLayout(null);
        topPanel.setPreferredSize(new Dimension(700, 390)); // Fixe la hauteur de la zone supérieure

        JLabel lblNewLabel_5 = new JLabel("Nouvelle Commande");
        lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel_5.setBounds(241, 10, 339, 20);
        topPanel.add(lblNewLabel_5);

        JLabel lblNewLabel = new JLabel("Date Commande");
        lblNewLabel.setBounds(39, 45, 145, 16);
        topPanel.add(lblNewLabel);

	     //date du jour par défaut
	     javax.swing.SpinnerDateModel dateModel = new javax.swing.SpinnerDateModel(new java.util.Date(), null, null, java.util.Calendar.DAY_OF_MONTH);
	     spinnerDate = new javax.swing.JSpinner(dateModel);
	
	     javax.swing.JSpinner.DateEditor dateEditor = new javax.swing.JSpinner.DateEditor(spinnerDate, "yyyy-MM-dd");
	     spinnerDate.setEditor(dateEditor);
	     spinnerDate.setFont(new Font("Tahoma", Font.BOLD, 14));
	     spinnerDate.setBounds(150, 40, 150, 25);
	     topPanel.add(spinnerDate);

        // -- Panel Client --
        JPanel panel = new JPanel();
        panel.setBorder(new LineBorder(new Color(0, 0, 0)));
        panel.setBounds(37, 80, 676, 131);
        topPanel.add(panel);
        panel.setLayout(null);

        JLabel lblNewLabel_1 = new JLabel("Id Client");
        lblNewLabel_1.setBounds(22, 24, 105, 13);
        panel.add(lblNewLabel_1);

        textField_1 = new JTextField();
        textField_1.setBounds(122, 21, 89, 19);
        panel.add(textField_1);
        textField_1.setColumns(10);

        JButton btnNewButton = new JButton("Chercher");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!textField_1.getText().isEmpty()) {
                    try {
                        ClientDTO dto = new ClientController().getClientDTO(Integer.valueOf(textField_1.getText()));
                        textField_2.setText(dto.getNom());
                        textField_3.setText(String.valueOf(dto.getCapital()));
                        textField_4.setText(dto.getAdresse());
                        new CommandeController().associerClient(dto);
                    } catch (ClientNotFoundException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Message", JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Merci d'indiquer un Id valide de client!", "Message", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        btnNewButton.setBounds(247, 20, 117, 21);
        panel.add(btnNewButton);

        textField_2 = new JTextField();
        textField_2.setFont(new Font("Dialog", Font.BOLD, 14));
        textField_2.setEnabled(false);
        textField_2.setBounds(122, 67, 201, 19);
        panel.add(textField_2);

        textField_3 = new JTextField();
        textField_3.setFont(new Font("Dialog", Font.BOLD, 14));
        textField_3.setEnabled(false);
        textField_3.setBounds(412, 67, 183, 19);
        panel.add(textField_3);

        JLabel lblNewLabel_2 = new JLabel("Nom Client");
        lblNewLabel_2.setBounds(22, 73, 105, 13);
        panel.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("Capital");
        lblNewLabel_3.setBounds(333, 70, 69, 13);
        panel.add(lblNewLabel_3);

        JLabel lblNewLabel_4 = new JLabel("Adresse");
        lblNewLabel_4.setBounds(22, 108, 89, 13);
        panel.add(lblNewLabel_4);

        textField_4 = new JTextField();
        textField_4.setFont(new Font("Dialog", Font.BOLD, 14));
        textField_4.setEnabled(false);
        textField_4.setBounds(121, 105, 474, 19);
        panel.add(textField_4);

        // -- Panel Produit --
        JPanel panel_1 = new JPanel();
        panel_1.setBorder(new LineBorder(new Color(0, 0, 0)));
        panel_1.setBounds(39, 230, 674, 120);
        topPanel.add(panel_1);
        panel_1.setLayout(null);

        JLabel lblNewLabel_7 = new JLabel("Produits en stock");
        lblNewLabel_7.setBounds(10, 14, 118, 13);
        panel_1.add(lblNewLabel_7);

        comboBox = new JComboBox<Object>();
        comboBox.setModel(new DefaultComboBoxModel<Object>(new String[]{"Sélectionner un produit"}));
        comboBox.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (comboBox.getSelectedIndex() > 0) {
                    ProduitDTO dto = (ProduitDTO) comboBox.getSelectedItem();
                    textField_6.setText(dto.getLibelle());
                    textField_7.setText(String.valueOf(dto.getPrix()));
                } else {
                    textField_6.setText("");
                    textField_7.setText("");
                }
            }
        });
        comboBox.setBounds(129, 10, 438, 25);
        panel_1.add(comboBox);

        JLabel lblNewLabel_8 = new JLabel("Désignation");
        lblNewLabel_8.setBounds(10, 68, 132, 13);
        panel_1.add(lblNewLabel_8);

        textField_6 = new JTextField();
        textField_6.setFont(new Font("Dialog", Font.BOLD, 14));
        textField_6.setEnabled(false);
        textField_6.setBounds(83, 65, 210, 25);
        panel_1.add(textField_6);

        JLabel lblNewLabel_9 = new JLabel("Prix");
        lblNewLabel_9.setBounds(303, 68, 45, 13);
        panel_1.add(lblNewLabel_9);

        textField_7 = new JTextField();
        textField_7.setFont(new Font("Dialog", Font.BOLD, 14));
        textField_7.setEnabled(false);
        textField_7.setBounds(338, 65, 96, 25);
        panel_1.add(textField_7);

        JLabel lblNewLabel_6 = new JLabel("Qté");
        lblNewLabel_6.setBounds(444, 68, 45, 13);
        panel_1.add(lblNewLabel_6);

        textField_5 = new JTextField();
        textField_5.setHorizontalAlignment(SwingConstants.CENTER);
        textField_5.setText("1");
        textField_5.setBounds(480, 65, 64, 25);
        panel_1.add(textField_5);

        JButton btnNewButton_1 = new JButton("Ajouter");
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DefaultTableModel model = (DefaultTableModel) table_1.getModel();
                if (comboBox.getSelectedIndex() > 0) {
                    ProduitDTO pdto = (ProduitDTO) comboBox.getSelectedItem();
                    if (new Ligne_commandeController().exists(pdto)) {
                        JOptionPane.showMessageDialog(null, "Produit déjà ajouté à votre commande!", "Message", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        int qt = Integer.valueOf(textField_5.getText());
                        Ligne_CommandeDTO ligne = new Ligne_commandeController().newLigne(qt, pdto);
                        
                        if (ligne != null) {
                            Vector<Object> row = new Vector<Object>();
                            row.add(ligne.getProduit().getId());
                            row.add(ligne.getProduit().getLibelle());
                            row.add(ligne.getQuantite());
                            row.add(ligne.getProduit().getPrix());
                            row.add(ligne.getSous_total());
                            model.addRow(row);

                            new CommandeController().ajouterLigne(ligne);
                            textField_8.setText(String.valueOf(new CommandeController().getCommande().getTotal()));
                        } else {
                            JOptionPane.showMessageDialog(null, "Quantité insuffisante en stock!", "Attention", JOptionPane.WARNING_MESSAGE);
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Vous devez sélectionner un produit!", "Message", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        btnNewButton_1.setBounds(560, 65, 100, 25);
        panel_1.add(btnNewButton_1);

        contentPane.add(topPanel, BorderLayout.NORTH);

        // =========================================================
        // PANNEAU CENTRAL (Tableau dynamique)
        // =========================================================
        table_1 = new JTable();
        Vector<Vector<Object>> data = new Vector<Vector<Object>>();
        Vector<String> titles = new Vector<String>(List.of("Référence", "Désignation", "QTE", "Prix", "Sous Total"));
        table_1.setModel(new DefaultTableModel(data, titles));
        
        JScrollPane scrollPane = new JScrollPane(table_1);
        // Le scrollPane prend tout l'espace restant automatiquement grâce à BorderLayout.CENTER
        contentPane.add(scrollPane, BorderLayout.CENTER);

        // =========================================================
        // PANNEAU BAS (Total et Bouton Enregistrer)
        // =========================================================
        // Aligné à droite (FlowLayout.RIGHT)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));

        JLabel lblNewLabel_10 = new JLabel("Total Commande :");
        lblNewLabel_10.setFont(new Font("Tahoma", Font.BOLD, 12));
        bottomPanel.add(lblNewLabel_10);

        textField_8 = new JTextField();
        textField_8.setForeground(Color.BLUE);
        textField_8.setFont(new Font("Tahoma", Font.BOLD, 14));
        textField_8.setEditable(false);
        textField_8.setPreferredSize(new Dimension(120, 30));
        bottomPanel.add(textField_8);

        JButton btnNewButton_2 = new JButton("Enregistrer");
        btnNewButton_2.setPreferredSize(new Dimension(120, 30));
        btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CommandeController ctr = new CommandeController();
                
                if (textField_2.getText().isEmpty() || table_1.getModel().getRowCount() == 0) {
                    JOptionPane.showMessageDialog(null, "Merci de compléter les données de la commande (Client et Produits) !", "Message", JOptionPane.WARNING_MESSAGE);
                } else {
                    java.util.Date date = (java.util.Date) spinnerDate.getValue();
                    new CommandeController().getCommande().setDatecmd(date);
                    
                    ctr.saveCommande(ctr.getCommande());
                    JOptionPane.showMessageDialog(null, "Commande enregistrée avec succès...", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    
                    new ProduitController().decrease_stock();
                    remplircombo();
                    new CommandeController().initialiserCommande();
                    
                    // Réinitialiser les champs
                    spinnerDate.setValue(new java.util.Date()); 
                    textField_1.setText("");
                    textField_2.setText("");
                    textField_3.setText("");
                    textField_4.setText("");
                    textField_5.setText("1");
                    textField_6.setText("");
                    textField_7.setText("");
                    textField_8.setText("");
                    comboBox.setSelectedIndex(0);
                    
                    DefaultTableModel model = (DefaultTableModel) table_1.getModel();
                    model.setRowCount(0);
                }
            }
        });
        bottomPanel.add(btnNewButton_2);

        contentPane.add(bottomPanel, BorderLayout.SOUTH);
    }
}