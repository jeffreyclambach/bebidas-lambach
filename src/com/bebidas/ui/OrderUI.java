// substitua o conteúdo atual de OrderUI pela versão abaixo
package com.bebidas.ui;

import com.bebidas.dao.ClientDAO;
import com.bebidas.dao.DrinkDAO;
import com.bebidas.dao.OrderDAO;
import com.bebidas.util.DBConnection;

import com.bebidas.model.Client;
import com.bebidas.model.Drink;
import com.bebidas.model.Order;
import com.bebidas.model.OrderItem;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;


public class OrderUI extends JFrame {

    private final JFrame parent;
    private JComboBox<Client> cbCliente;
    private JComboBox<Drink> cbBebida;
    private JSpinner spQuantidade;
    private JComboBox<String> cbPagamento;

    public OrderUI(JFrame parent) {
        this.parent = parent;
        setTitle("Cadastro de Pedido");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(UITheme.BG);

        initComponents();
        pack();
        setLocationRelativeTo(parent);
        carregarClientes();
        carregarBebidas();
    }

    private void initComponents() {
        JLabel lblTitulo = new JLabel("Cadastro de Pedido");
        lblTitulo.setFont(UITheme.subtitleFont());
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblCliente = new JLabel("Cliente:");
        JLabel lblBebida = new JLabel("Bebida:");
        JLabel lblQtd = new JLabel("Quantidade:");
        JLabel lblPag = new JLabel("Forma de Pagamento:");
        lblCliente.setFont(UITheme.labelFont());
        lblBebida.setFont(UITheme.labelFont());
        lblQtd.setFont(UITheme.labelFont());
        lblPag.setFont(UITheme.labelFont());

        cbCliente = new JComboBox<>();
        cbBebida = new JComboBox<>();
        spQuantidade = new JSpinner(new SpinnerNumberModel(1, 1, 500, 1));
        cbPagamento = new JComboBox<>(new String[]{"Dinheiro", "Cartão", "Pix"});

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.LINE_END;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblCliente, gbc);
        gbc.gridy++;
        form.add(lblBebida, gbc);
        gbc.gridy++;
        form.add(lblQtd, gbc);
        gbc.gridy++;
        form.add(lblPag, gbc);

        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.gridx = 1; gbc.gridy = 0;
        form.add(cbCliente, gbc);
        gbc.gridy++;
        form.add(cbBebida, gbc);
        gbc.gridy++;
        form.add(spQuantidade, gbc);
        gbc.gridy++;
        form.add(cbPagamento, gbc);

        JButton btnCadastrar = UITheme.primaryButton("Cadastrar Pedido");
        JButton btnFechar = UITheme.secondaryButton("Fechar");

        btnCadastrar.addActionListener(e -> cadastrarPedido());
        btnFechar.addActionListener(e -> dispose());

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(btnCadastrar);
        buttons.add(Box.createHorizontalStrut(10));
        buttons.add(btnFechar);

        JPanel card = UITheme.createCardPanel(new BorderLayout(15, 15));
        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(form, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BG);
        wrapper.setBorder(new EmptyBorder(20, 30, 20, 30));
        wrapper.add(card);

        setContentPane(wrapper);
    }

private void carregarClientes() {
    cbCliente.removeAllItems();
    try (Connection conn = DBConnection.getConnection()) {
        ClientDAO dao = new ClientDAO(conn);   // ou ClienteDAO
        List<Client> lista = dao.listAll();
        for (Client c : lista) {
            cbCliente.addItem(c);
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Erro ao carregar clientes: " + ex.getMessage(),
                "Erro de BD",
                JOptionPane.ERROR_MESSAGE);
    }
}



    private void carregarBebidas() {
        cbBebida.removeAllItems();
        try (Connection conn = DBConnection.getConnection()) {
            DrinkDAO dao = new DrinkDAO(conn);
            List<Drink> drinks = dao.listAll();
            for (Drink d : drinks) {
                cbBebida.addItem(d);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro ao carregar bebidas: " + ex.getMessage(),
                    "Erro de BD",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

private void cadastrarPedido() {
    Client cliente = (Client) cbCliente.getSelectedItem();
    Drink bebida  = (Drink) cbBebida.getSelectedItem();
    int qtd       = (Integer) spQuantidade.getValue();
    String pagamento = (String) cbPagamento.getSelectedItem();

    if (cliente == null || bebida == null) {
        JOptionPane.showMessageDialog(this, "Selecione cliente e bebida.");
        return;
    }

    // Monta objeto Order (em memória)
    Order pedido = new Order(0, cliente);
    pedido.addItem(new OrderItem(bebida, qtd)); // se quiser vários itens, depois você expande

    double total = pedido.calculateTotal();

    // Persiste no banco
    try (Connection conn = DBConnection.getConnection()) {
        OrderDAO dao = new OrderDAO(conn);
        dao.createOrder(pedido);
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Erro ao salvar pedido: " + ex.getMessage(),
                "Erro de BD",
                JOptionPane.ERROR_MESSAGE);
        return;
    }

    String resumo = "Cliente: " + cliente.getName() +
            "\nBebida: " + bebida.getName() +
            "\nQuantidade: " + qtd +
            "\nForma de Pagamento: " + pagamento +
            String.format("\nTotal: R$ %.2f", total);

    JOptionPane.showMessageDialog(this, resumo,
            "Pedido criado com sucesso",
            JOptionPane.INFORMATION_MESSAGE);

    new ThankYouFrame(this).setVisible(true);
}

}
