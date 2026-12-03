/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.ui;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PanelProdukByCode extends JFrame {

    public PanelProdukByCode() {
        setTitle("Panel Produk (Kode)");
        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Info Produk"));
        panel.add(new JLabel("Nama Produk:"));
        panel.add(new JTextField(12));
        panel.add(new JLabel("Stok Awal:"));
        panel.add(new JTextField(12));
        add(panel);
        pack();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new PanelProdukByCode().setVisible(true));
    }
}
