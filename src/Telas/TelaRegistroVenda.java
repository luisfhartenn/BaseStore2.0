package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import Model.ConexaoDB;

public class TelaRegistroVenda extends JFrame {

    // Modelo de tabela temporário para armazenar o "Carrinho de Compras"
    private DefaultTableModel carrinhoModel;

    public TelaRegistroVenda(DefaultTableModel modeloTabelaDashboard) {
        setTitle("Registrar Venda - Frente de Caixa");
        setSize(500, 600); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // --- SEÇÃO DA VENDA (CAPA) ---
        JLabel lblData = new JLabel("Data (DD/MM/AAAA):");
        lblData.setBounds(30, 20, 150, 25);
        add(lblData);
        
        JTextField txtData = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        txtData.setBounds(180, 20, 100, 25);
        add(txtData);

        JLabel lblIdCliente = new JLabel("ID do Cliente:");
        lblIdCliente.setBounds(30, 60, 150, 25);
        add(lblIdCliente);
        
        JTextField txtIdCliente = new JTextField();
        txtIdCliente.setBounds(180, 60, 100, 25);
        add(txtIdCliente);

        // Linha divisória visual
        JSeparator sep = new JSeparator();
        sep.setBounds(30, 100, 420, 10);
        add(sep);

        // --- SEÇÃO DOS ITENS (CARRINHO) ---
        JLabel lblIdProduto = new JLabel("ID do Produto:");
        lblIdProduto.setBounds(30, 120, 150, 25);
        add(lblIdProduto);
        
        JTextField txtIdProduto = new JTextField();
        txtIdProduto.setBounds(180, 120, 100, 25);
        add(txtIdProduto);

        JLabel lblQtd = new JLabel("Quantidade (1 a 10):");
        lblQtd.setBounds(30, 160, 150, 25);
        add(lblQtd);
        
        JTextField txtQtd = new JTextField();
        txtQtd.setBounds(180, 160, 100, 25);
        add(txtQtd);

        JButton btnAdicionarItem = new JButton("Adicionar ao Carrinho");
        btnAdicionarItem.setBackground(new Color(0, 51, 153));
        btnAdicionarItem.setForeground(Color.WHITE);
        btnAdicionarItem.setBounds(300, 160, 150, 25);
        add(btnAdicionarItem);

        // Tabela visual do Carrinho de Compras
        String[] colunasCarrinho = {"ID Produto", "Quantidade"};
        carrinhoModel = new DefaultTableModel(colunasCarrinho, 0);
        JTable tblCarrinho = new JTable(carrinhoModel);
        JScrollPane scrollCarrinho = new JScrollPane(tblCarrinho);
        scrollCarrinho.setBounds(30, 210, 420, 150);
        add(scrollCarrinho);

        // --- FINALIZAÇÃO ---
        JButton btnRegistrar = new JButton("Registrar Venda");
        btnRegistrar.setBackground(new Color(255, 102, 0));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setBounds(150, 390, 200, 40);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnRegistrar);

        // Validar e adicionar o item à tabela do carrinho
        btnAdicionarItem.addActionListener(e -> {
            // Regex para garantir que a quantidade seja um número entre 1 e 10
            if (!txtQtd.getText().matches("^([1-9]|10)$")) {
                JOptionPane.showMessageDialog(null, "A quantidade deve ser um número inteiro de 1 a 10.");
                return;
            }
            if (!txtIdProduto.getText().matches("[0-9]+")) {
                JOptionPane.showMessageDialog(null, "O ID do Produto deve conter apenas números.");
                return;
            }
            
            carrinhoModel.addRow(new Object[]{txtIdProduto.getText(), txtQtd.getText()});
            txtIdProduto.setText("");
            txtQtd.setText("");
        });

        // Salvar a venda inteira no Banco de Dados (Controle de Transação)
        btnRegistrar.addActionListener(e -> {
            
            if(txtData.getText().isEmpty() || txtIdCliente.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha a Data e o ID do Cliente.");
                return;
            }
            
            if(carrinhoModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "O carrinho está vazio. Adicione pelo menos um produto.");
                return;
            }

            if (!txtData.getText().matches("[0-9]{2}/[0-9]{2}/[0-9]{4}") || !txtIdCliente.getText().matches("[0-9]+")) {
                JOptionPane.showMessageDialog(null, "Data (DD/MM/AAAA) ou ID do Cliente com formato inválido.");
                return;
            }

            String sqlVenda = "INSERT INTO vendas (data_venda, id_cliente) VALUES (?, ?)";
            String sqlItem = "INSERT INTO itens_venda (id_venda, id_produto, quantidade) VALUES (?, ?, ?)";

            Connection conn = null;
            try {
                conn = ConexaoDB.conectar();
                // Desativa o auto-commit para garantir que ou salva a venda e os itens, ou nada é salvo
                conn.setAutoCommit(false); 

                // Grava a Capa da Venda
                DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate dataLocal = LocalDate.parse(txtData.getText(), formatoBR);
                java.sql.Date dataSQL = java.sql.Date.valueOf(dataLocal);

                PreparedStatement stmtVenda = conn.prepareStatement(sqlVenda, Statement.RETURN_GENERATED_KEYS);
                stmtVenda.setDate(1, dataSQL);
                stmtVenda.setInt(2, Integer.parseInt(txtIdCliente.getText()));
                stmtVenda.executeUpdate();

                // Pega o ID da Venda que o MySQL acabou de criar
                ResultSet rs = stmtVenda.getGeneratedKeys();
                int idVendaGerada = 0;
                if (rs.next()) {
                    idVendaGerada = rs.getInt(1);
                }

                // Itera sobre o Carrinho e grava os Itens no banco
                PreparedStatement stmtItem = conn.prepareStatement(sqlItem);
                for (int i = 0; i < carrinhoModel.getRowCount(); i++) {
                    int idProd = Integer.parseInt(carrinhoModel.getValueAt(i, 0).toString());
                    int qtd = Integer.parseInt(carrinhoModel.getValueAt(i, 1).toString());
                    
                    stmtItem.setInt(1, idVendaGerada);
                    stmtItem.setInt(2, idProd);
                    stmtItem.setInt(3, qtd);
                    stmtItem.executeUpdate();
                }

                // Efetiva a transação
                conn.commit();

                // Recarrega todo o painel de vendas simulando um clique no botão do dashboard (para forçar o cálculo matemático correto)
                JOptionPane.showMessageDialog(null, "Venda registrada com sucesso! ID da Venda: " + idVendaGerada);
                
                // Em vez de adicionar uma linha em branco ou sem cálculo real no modelo, é fechada a tela e avisado para atualizar.
                JOptionPane.showMessageDialog(null, "Por favor, clique na aba 'Vendas' novamente para visualizar os totais atualizados.");
                dispose();

            } catch (Exception ex) {
                if (conn != null) {
                    try { conn.rollback(); } catch (SQLException ex2) {} 
                }
                
                if (ex.getMessage().contains("a foreign key constraint fails")) {
                    JOptionPane.showMessageDialog(null, "Erro de Integridade: Um dos IDs de Cliente ou Produto não existe no banco de dados.");
                } else {
                    JOptionPane.showMessageDialog(null, "Erro na transação da venda: " + ex.getMessage());
                }
            } finally {
                if (conn != null) {
                    try { conn.close(); } catch (SQLException ex3) {}
                }
            }
        });
    }
}