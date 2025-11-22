package com.bebidas.ui;

import com.bebidas.dao.ClientDAO;
import com.bebidas.model.Client;
import com.bebidas.util.DBConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;

public class ClientFrame extends JFrame {

    private final JFrame parent;
    private JTextField tfNome;
    private JTextField tfEmail;
    private JTextField tfTelefone;
    private JTextField tfCpf;
    private JTextField tfEndereco;

    public ClientFrame(JFrame parent) {
        this.parent = parent;
        setTitle("Bebidas Lambach - Clientes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(UITheme.BG);

        initComponents();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        JLabel lblTitulo = new JLabel("Cadastro de Clientes");
        lblTitulo.setFont(UITheme.subtitleFont());
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblNome = new JLabel("Nome completo:");
        JLabel lblEmail = new JLabel("E-mail:");
        JLabel lblTel   = new JLabel("Telefone:");
        JLabel lblCpf   = new JLabel("CPF (opcional):");
        JLabel lblEnd   = new JLabel("Endereço:");

        lblNome.setFont(UITheme.labelFont());
        lblEmail.setFont(UITheme.labelFont());
        lblTel.setFont(UITheme.labelFont());
        lblCpf.setFont(UITheme.labelFont());
        lblEnd.setFont(UITheme.labelFont());

        tfNome     = new JTextField(25);
        tfEmail    = new JTextField(25);
        tfTelefone = new JTextField(15);
        tfCpf      = new JTextField(15);
        tfEndereco = new JTextField(30);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.LINE_END;

        // Coluna esquerda (labels)
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblNome, gbc);
        gbc.gridy++;
        form.add(lblEmail, gbc);
        gbc.gridy++;
        form.add(lblTel, gbc);
        gbc.gridy++;
        form.add(lblCpf, gbc);
        gbc.gridy++;
        form.add(lblEnd, gbc);

        // Coluna direita (inputs)
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.gridx = 1; gbc.gridy = 0;
        form.add(tfNome, gbc);
        gbc.gridy++;
        form.add(tfEmail, gbc);
        gbc.gridy++;
        form.add(tfTelefone, gbc);
        gbc.gridy++;
        form.add(tfCpf, gbc);
        gbc.gridy++;
        form.add(tfEndereco, gbc);

        JButton btnCadastrar = UITheme.primaryButton("Cadastrar");
        JButton btnLimpar    = UITheme.secondaryButton("Limpar");
        JButton btnFechar    = UITheme.secondaryButton("Fechar");

        btnCadastrar.addActionListener(e -> cadastrarCliente());
        btnLimpar.addActionListener(e -> limparCampos());
        btnFechar.addActionListener(e -> dispose());

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(btnCadastrar);
        buttons.add(Box.createHorizontalStrut(8));
        buttons.add(btnLimpar);
        buttons.add(Box.createHorizontalStrut(8));
        buttons.add(btnFechar);

        JPanel card = UITheme.createCardPanel(new BorderLayout(15, 15));
        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(form, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);
        card.setPreferredSize(new Dimension(520, 320));

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BG);
        wrapper.setBorder(new EmptyBorder(20, 20, 20, 20));
        wrapper.add(card, new GridBagConstraints());

        setContentPane(wrapper);
    }

    // === AQUI ESTÁ O MÉTODO cadastrarCliente() CORRETO, LIGADO AO BANCO ===
    private void cadastrarCliente() {
        String nome = tfNome.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Informe pelo menos o nome do cliente.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Client c = new Client();
        c.setName(nome);
        c.setEmail(tfEmail.getText().trim());
        c.setPhone(tfTelefone.getText().trim());
        // CPF e endereço por enquanto só ficam na tela

        try (Connection conn = DBConnection.getConnection()) {
            ClientDAO dao = new ClientDAO(conn); // usa com.bebidas.dao.ClientDAO
            dao.insert(c);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro ao salvar cliente: " + ex.getMessage(),
                    "Erro de BD",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Cliente cadastrado com sucesso!",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE);

        limparCampos();
    }

    private void limparCampos() {
        tfNome.setText("");
        tfEmail.setText("");
        tfTelefone.setText("");
        tfCpf.setText("");
        tfEndereco.setText("");
        tfNome.requestFocus();
    }
}
