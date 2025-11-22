package com.bebidas.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainMenuFrame extends JFrame {

    public MainMenuFrame() {
        setTitle("Bebidas Lambach - Menu Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(UITheme.BG);

        initComponents();
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        // Título principal
        JLabel lblTitulo = new JLabel("Bebidas Lambach");
        lblTitulo.setFont(UITheme.titleFont());
        lblTitulo.setForeground(UITheme.PRIMARY);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtítulo
        JLabel lblSub = new JLabel("Menu Principal");
        lblSub.setFont(UITheme.subtitleFont());
        lblSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Botões
        JButton btnClientes = UITheme.secondaryButton("Clientes");
        JButton btnBebidas = UITheme.secondaryButton("Bebidas");
        JButton btnPedidos = UITheme.secondaryButton("Pedidos");
        JButton btnSair = UITheme.dangerButton("Sair");

        Dimension buttonSize = new Dimension(220, 40);
        btnClientes.setMaximumSize(buttonSize);
        btnBebidas.setMaximumSize(buttonSize);
        btnPedidos.setMaximumSize(buttonSize);
        btnSair.setMaximumSize(buttonSize);

        btnClientes.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBebidas.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnPedidos.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSair.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Ações
        btnClientes.addActionListener(e -> new ClientFrame(this).setVisible(true));
        btnBebidas.addActionListener(e -> new DrinksCatalogFrame(this).setVisible(true));
        btnPedidos.addActionListener(e -> new OrderUI(this).setVisible(true));
        btnSair.addActionListener(e -> System.exit(0));

        // Coluna vertical centralizada
        Box coluna = Box.createVerticalBox();
        coluna.add(Box.createVerticalStrut(10));
        coluna.add(lblTitulo);
        coluna.add(Box.createVerticalStrut(8));
        coluna.add(lblSub);
        coluna.add(Box.createVerticalStrut(20));
        coluna.add(btnClientes);
        coluna.add(Box.createVerticalStrut(10));
        coluna.add(btnBebidas);
        coluna.add(Box.createVerticalStrut(10));
        coluna.add(btnPedidos);
        coluna.add(Box.createVerticalStrut(20));
        coluna.add(btnSair);
        coluna.add(Box.createVerticalStrut(10));

        // Card central
        JPanel card = UITheme.createCardPanel(new BorderLayout());
        card.add(coluna, BorderLayout.CENTER);
        card.setPreferredSize(new Dimension(360, 340));

        // Wrapper que CENTRALIZA o card na janela
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BG);
        wrapper.setBorder(new EmptyBorder(20, 20, 20, 20));
        wrapper.add(card, new GridBagConstraints());

        setContentPane(wrapper);
    }
}
