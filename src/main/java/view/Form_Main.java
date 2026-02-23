package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

public class Form_Main extends JFrame {

    private static final long serialVersionUID = 1L;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        EventQueue.invokeLater(() -> {
            try {
            	Form_Main frame = new Form_Main();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    } 

    public Form_Main() {
        setTitle("Logiciel de Gestion Commerciale");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setSize(550, 450);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout());
        
        // ==========================================
        // EN-TÊTE (Titre)
        // ==========================================
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185)); 
        headerPanel.setPreferredSize(new Dimension(100, 80));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel lblTitre = new JLabel("TABLEAU DE BORD", SwingConstants.CENTER);
        lblTitre.setForeground(Color.WHITE);
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 26));
        headerPanel.add(lblTitre, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);
        
        
        JPanel buttonsPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));
        
        JButton btnClients = createStyledButton("Gestion des Clients");
        JButton btnProduits = createStyledButton("Gestion des Produits");
        JButton btnCommandes = createStyledButton("Gestion des Commandes");
        
        
        btnClients.addActionListener(e -> new Form_Client().setVisible(true));
        btnProduits.addActionListener(e -> new Form_Produit().setVisible(true));
        btnCommandes.addActionListener(e -> new Form_Commande().setVisible(true));

        buttonsPanel.add(btnClients);
        buttonsPanel.add(btnProduits);
        buttonsPanel.add(btnCommandes);
        
        add(buttonsPanel, BorderLayout.CENTER);
        
        JLabel lblFooter = new JLabel("© 2026 - Système de gestion", SwingConstants.CENTER);
        lblFooter.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        lblFooter.setForeground(Color.GRAY);
        add(lblFooter, BorderLayout.SOUTH);
    }
    
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
        return btn;
    }
}