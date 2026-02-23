package view;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import controller.CommandeController;
import dto.CommandeDTO;
import dto.Ligne_CommandeDTO;

public class Form_Historique_Commandes extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tableCommandes;
    private JTable tableDetails;
    private List<CommandeDTO> listeCommandes; 

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Form_Historique_Commandes frame = new Form_Historique_Commandes();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Form_Historique_Commandes() {
        setTitle("Historique et Détails des Commandes");
        setBounds(150, 150, 800, 500);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                chargerHistorique();
            }
        });

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setDividerLocation(250); // Hauteur du tableau du haut
        contentPane.add(splitPane, BorderLayout.CENTER);

        // ==========================================
        // commandes
        // ==========================================
        tableCommandes = new JTable();
        Vector<String> titlesCmd = new Vector<>(List.of("N° Commande", "Date", "Client", "Montant Total"));
        tableCommandes.setModel(new DefaultTableModel(new Vector<>(), titlesCmd) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        });

        JScrollPane scrollCmd = new JScrollPane(tableCommandes);
        scrollCmd.setBorder(new TitledBorder("1. Liste des commandes (Cliquez sur une ligne pour voir le détail)"));
        splitPane.setTopComponent(scrollCmd);

        //clic sur cmd
        tableCommandes.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tableCommandes.getSelectedRow();
                if (row != -1) {
                    //recupere id cmd clique
                    int idCmd = (int) tableCommandes.getValueAt(row, 0);
                    afficherDetails(idCmd);
                }
            }
        });

        // ==========================================
        // detail cmd
        // ==========================================
        tableDetails = new JTable();
        Vector<String> titlesDetails = new Vector<>(List.of("Réf Produit", "Désignation", "Prix Unitaire", "Quantité", "Sous-Total"));
        tableDetails.setModel(new DefaultTableModel(new Vector<>(), titlesDetails) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        });

        JScrollPane scrollDetails = new JScrollPane(tableDetails);
        scrollDetails.setBorder(new TitledBorder("2. Produits contenus dans la commande sélectionnée"));
        splitPane.setBottomComponent(scrollDetails);
    }

    //charger liste principale au démarrage
    private void chargerHistorique() {
        DefaultTableModel modelCmd = (DefaultTableModel) tableCommandes.getModel();
        modelCmd.setRowCount(0);

        try {
            listeCommandes = new CommandeController().getAllCommandes();
            
            if (listeCommandes != null) {
                for (CommandeDTO cmd : listeCommandes) {
                    Vector<Object> row = new Vector<>();
                    row.add(cmd.getIdcmd());
                    row.add(cmd.getDatecmd());
                    row.add(cmd.getClient() != null ? cmd.getClient().getNom() : "Client inconnu");
                    row.add(cmd.getTotal() + " DH");
                    modelCmd.addRow(row);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    //afficher détails selon la commande cliquée
    private void afficherDetails(int idCommandeCliquee) {
        DefaultTableModel modelDetails = (DefaultTableModel) tableDetails.getModel();
        modelDetails.setRowCount(0);

        if (listeCommandes != null) {
            //cherche cmd
            for (CommandeDTO cmd : listeCommandes) {
                if (cmd.getIdcmd() == idCommandeCliquee) {
                    
                    // affiche les lignes
                    if (cmd.getLignes() != null) {
                        for (Ligne_CommandeDTO ligne : cmd.getLignes()) {
                            Vector<Object> row = new Vector<>();
                            if (ligne.getProduit() != null) {
                                row.add(ligne.getProduit().getId());
                                row.add(ligne.getProduit().getLibelle());
                                row.add(ligne.getProduit().getPrix() + " DH");
                            } else {
                                row.add("-");
                                row.add("Produit supprimé");
                                row.add("-");
                            }
                            row.add(ligne.getQuantite());
                            row.add(ligne.getSous_total() + " DH");
                            modelDetails.addRow(row);
                        }
                    }
                    break; 
                }
            }
        }
    }
}