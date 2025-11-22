package com.bebidas.ui;

import com.bebidas.util.DBConnection;
import com.bebidas.dao.DrinkDAO;
import com.bebidas.model.Drink;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

public class DrinksCatalogFrame extends JFrame {

    private final JFrame parent;
    private JTable table;
    private DefaultTableModel model;

    public DrinksCatalogFrame(JFrame parent) {
        this.parent = parent;
        setTitle("Bebidas Lambach - Catálogo de Bebidas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(UITheme.BG);

        initComponents();
        pack();
        setLocationRelativeTo(parent);
        carregarBebidas();
    }

    private void initComponents() {
        JLabel lblTitulo = new JLabel("Catálogo de Bebidas");
        lblTitulo.setFont(UITheme.subtitleFont());
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        model = new DefaultTableModel(
                new Object[]{"ID", "Nome", "Marca", "Tipo", "Preço (R$)", "Estoque"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        table = new JTable(model);
        table.setRowHeight(22);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));

        // Centralizar algumas colunas
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(center); // ID
        table.getColumnModel().getColumn(4).setCellRenderer(center); // Preço
        table.getColumnModel().getColumn(5).setCellRenderer(center); // Estoque

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JButton btnAtualizar = UITheme.secondaryButton("Atualizar");
        JButton btnFechar    = UITheme.secondaryButton("Fechar");

        btnAtualizar.addActionListener(e -> carregarBebidas());
        btnFechar.addActionListener(e -> dispose());

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(btnAtualizar);
        buttons.add(Box.createHorizontalStrut(10));
        buttons.add(btnFechar);

        JPanel card = UITheme.createCardPanel(new BorderLayout(10, 10));
        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);
        card.setPreferredSize(new Dimension(650, 350));

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BG);
        wrapper.setBorder(new EmptyBorder(20, 20, 20, 20));
        wrapper.add(card, new GridBagConstraints());

        setContentPane(wrapper);
    }

    private void carregarBebidas() {
        model.setRowCount(0);
        try (Connection conn = DBConnection.getConnection()) {
            DrinkDAO dao = new DrinkDAO(conn);
            List<Drink> drinks = dao.listAll();
            for (Drink d : drinks) {
                model.addRow(new Object[]{
                        d.getId(),
                        d.getName(),
                        d.getBrand(),
                        d.getType(),
                        String.format("%.2f", d.getPrice()),
                        d.getStock()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro ao carregar catálogo: " + ex.getMessage(),
                    "Erro de BD",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
