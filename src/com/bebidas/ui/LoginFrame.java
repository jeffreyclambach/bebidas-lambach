package com.bebidas.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField tfLogin;
    private JPasswordField pfSenha;

    public LoginFrame() {
        setTitle("Bebidas Lambach - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(UITheme.BG);

        initComponents();
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JLabel lblTitulo = new JLabel("Bebidas Lambach");
        lblTitulo.setFont(UITheme.titleFont());
        lblTitulo.setForeground(UITheme.PRIMARY);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblLogin = new JLabel("Login:");
        JLabel lblSenha = new JLabel("Senha:");
        lblLogin.setFont(UITheme.labelFont());
        lblSenha.setFont(UITheme.labelFont());

        tfLogin = new JTextField(18);
        pfSenha = new JPasswordField(18);

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.LINE_END;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblLogin, gbc);
        gbc.gridy++;
        form.add(lblSenha, gbc);

        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.gridx = 1; gbc.gridy = 0;
        form.add(tfLogin, gbc);
        gbc.gridy++;
        form.add(pfSenha, gbc);

        JButton btnEntrar = UITheme.primaryButton("Entrar");
        JButton btnSair = UITheme.dangerButton("Sair");

        btnEntrar.addActionListener(e -> doLogin());
        btnSair.addActionListener(e -> System.exit(0));

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(btnEntrar);
        buttons.add(Box.createHorizontalStrut(10));
        buttons.add(btnSair);

        JPanel card = UITheme.createCardPanel(new BorderLayout(15, 15));
        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(form, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BG);
        wrapper.setBorder(new EmptyBorder(30, 30, 30, 30));
        wrapper.add(card);

        setContentPane(wrapper);
    }

    private void doLogin() {
        String login = tfLogin.getText().trim();
        String senha = new String(pfSenha.getPassword());

        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Informe login e senha.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        new MainMenuFrame().setVisible(true);
        dispose();
    }
}
