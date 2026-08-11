package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import Model.ConexaoDB;

public class TelaDashboard extends JFrame {

    private JPanel painelCentral;

    public TelaDashboard() {
        setTitle("BaseStore - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Menu Lateral ---
        JPanel painelLateral = new JPanel();
        painelLateral.setLayout(new GridLayout(8, 1, 5, 15));
        painelLateral.setBackground(new Color(0, 0, 153));
        painelLateral.setPreferredSize(new Dimension(200, 600));

        JLabel lblLogo = new JLabel("BaseStore", SwingConstants.CENTER);
        lblLogo.setForeground(new Color(255, 102, 0));
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        painelLateral.add(lblLogo);

        JButton btnDashboard = criarBotaoMenu("Dashboard");
        JButton btnProdutos = criarBotaoMenu("Produtos");
        JButton btnFornecedores = criarBotaoMenu("Fornecedores");
        JButton btnClientes = criarBotaoMenu("Clientes");
        JButton btnVendas = criarBotaoMenu("Vendas");
        JButton btnSair = criarBotaoMenu("Sair");

        painelLateral.add(btnDashboard);
        painelLateral.add(btnProdutos);
        painelLateral.add(btnFornecedores);
        painelLateral.add(btnClientes);
        painelLateral.add(btnVendas);
        painelLateral.add(btnSair);

        add(painelLateral, BorderLayout.WEST);

        // --- Área Central Dinâmica ---
        painelCentral = new JPanel(new BorderLayout());
        painelCentral.setBackground(Color.WHITE);
        painelCentral.add(new JLabel("Bem-vindo ao BaseStore! Selecione uma opção ao lado.", SwingConstants.CENTER), BorderLayout.CENTER);
        add(painelCentral, BorderLayout.CENTER);

        // --- Ações do Menu ---
        btnDashboard.addActionListener(e -> mostrarPainelHome());
        btnProdutos.addActionListener(e -> mostrarPainelProdutos());
        btnClientes.addActionListener(e -> mostrarPainelClientes());
        btnFornecedores.addActionListener(e -> mostrarPainelFornecedores());
        btnVendas.addActionListener(e -> mostrarPainelVendas());
        
        btnSair.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            dispose();
        });
    }
    
    private void mostrarPainelHome() {
        painelCentral.removeAll(); 
        
        // Restaura a mensagem inicial
        painelCentral.add(new JLabel("Bem-vindo ao BaseStore! Selecione uma opção ao lado.", SwingConstants.CENTER), BorderLayout.CENTER);
        
        // Atualiza a tela
        painelCentral.revalidate();
        painelCentral.repaint();
    }

    private void mostrarPainelProdutos() {
        painelCentral.removeAll(); 

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblTitulo = new JLabel("Lista de Produtos");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        JButton btnNovoProduto = new JButton("+ Novo Produto");
        btnNovoProduto.setBackground(new Color(255, 102, 0));
        btnNovoProduto.setForeground(Color.WHITE);
        painelTopo.add(btnNovoProduto, BorderLayout.EAST);

        String[] colunas = {"ID", "Nome do Produto", "Preço (R$)"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);

        String sql = "SELECT id_produto, nome_produto, preco FROM produtos";
        try (java.sql.Connection conn = ConexaoDB.conectar();
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery()) {
     
            while (rs.next()) {
                // Formatação fina para o preço aparecer com duas casas decimais (ex: 99.90)
                double preco = rs.getDouble("preco");
                String precoFormatado = String.format("%.2f", preco).replace(".", ",");

                modeloTabela.addRow(new Object[]{
                    rs.getInt("id_produto"), 
                    rs.getString("nome_produto"), 
                    precoFormatado
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao carregar produtos: " + ex.getMessage());
        }

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        btnNovoProduto.addActionListener(e -> {
            new TelaCadastroProduto(modeloTabela).setVisible(true);
        });

        painelCentral.revalidate();
        painelCentral.repaint();
    }
    
    private void mostrarPainelClientes() {
        painelCentral.removeAll(); 

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblTitulo = new JLabel("Lista de Clientes");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        JButton btnNovoCliente = new JButton("+ Novo Cliente");
        btnNovoCliente.setBackground(new Color(255, 102, 0));
        btnNovoCliente.setForeground(Color.WHITE);
        painelTopo.add(btnNovoCliente, BorderLayout.EAST);

        String[] colunas = {"ID", "Nome do Cliente", "CPF", "E-Mail", "Endereço", "Telefone"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);

        String sql = "SELECT c.id_cliente, c.nome_cliente, c.cpf_cliente, c.email_cliente, " +
                     "CONCAT_WS(', ', e.rua, e.numero, e.bairro, e.cidade) AS endereco_completo, " +
                     "t.num_telef " +
                     "FROM clientes c " +
                     "LEFT JOIN endereco_clientes e ON c.id_cliente = e.id_cliente " +
                     "LEFT JOIN telefone_clientes t ON c.id_cliente = t.id_cliente";

        try (java.sql.Connection conn = ConexaoDB.conectar();
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                modeloTabela.addRow(new Object[]{
                    rs.getInt("id_cliente"),
                    rs.getString("nome_cliente"),
                    rs.getString("cpf_cliente"),
                    rs.getString("email_cliente"),
                    rs.getString("endereco_completo") != null ? rs.getString("endereco_completo") : "Não informado",
                    rs.getString("num_telef") != null ? rs.getString("num_telef") : "Não informado"
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao carregar clientes do Banco de Dados: " + ex.getMessage());
        }

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        btnNovoCliente.addActionListener(e -> {
            new TelaCadastroCliente(modeloTabela).setVisible(true);
        });

        painelCentral.revalidate();
        painelCentral.repaint();
    }
        
    private void mostrarPainelFornecedores() {
        painelCentral.removeAll(); 

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblTitulo = new JLabel("Lista de Fornecedores");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        JButton btnNovoFornecedor = new JButton("+ Novo Fornecedor");
        btnNovoFornecedor.setBackground(new Color(255, 102, 0));
        btnNovoFornecedor.setForeground(Color.WHITE);
        painelTopo.add(btnNovoFornecedor, BorderLayout.EAST);

        String[] colunas = {"ID", "Nome do Fornecedor", "CNPJ", "E-Mail", "Endereço", "Telefone"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);

        String sql = "SELECT id_fornecedor, nome_fornecedor, cnpj_fornecedor, email_fornecedor, endereco_fornecedor, telefone_fornecedor FROM fornecedores";

        try (java.sql.Connection conn = ConexaoDB.conectar();
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String email = rs.getString("email_fornecedor") != null ? rs.getString("email_fornecedor") : "";
                String endereco = rs.getString("endereco_fornecedor") != null ? rs.getString("endereco_fornecedor") : "";
                String telefone = rs.getString("telefone_fornecedor") != null ? rs.getString("telefone_fornecedor") : "";

                modeloTabela.addRow(new Object[]{
                    rs.getInt("id_fornecedor"),
                    rs.getString("nome_fornecedor"),
                    rs.getString("cnpj_fornecedor"),
                    email,
                    endereco,
                    telefone
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao carregar fornecedores do Banco de Dados: " + ex.getMessage());
        }

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        btnNovoFornecedor.addActionListener(e -> {
            new TelaCadastroFornecedor(modeloTabela).setVisible(true);
        });

        painelCentral.revalidate();
        painelCentral.repaint();
    }
        
    private void mostrarPainelVendas() {
        painelCentral.removeAll();

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblTitulo = new JLabel("Lista de Vendas");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        JButton btnNovaVenda = new JButton("+ Nova Venda");
        btnNovaVenda.setBackground(new Color(255, 102, 0));
        btnNovaVenda.setForeground(Color.WHITE);
        painelTopo.add(btnNovaVenda, BorderLayout.EAST);

        String[] colunas = {"ID Venda", "ID Cliente", "Data", "Valor Total (R$)"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);

        String sql = "SELECT v.id_venda, v.id_cliente, v.data_venda, " +
                     "COALESCE(SUM(p.preco * i.quantidade), 0) AS valor_total " +
                     "FROM vendas v " +
                     "LEFT JOIN itens_venda i ON v.id_venda = i.id_venda " +
                     "LEFT JOIN produtos p ON i.id_produto = p.id_produto " +
                     "GROUP BY v.id_venda, v.id_cliente, v.data_venda";

        try (java.sql.Connection conn = ConexaoDB.conectar();
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery()) {

            // Formatador de data para converter do padrão Americano (MySQL) para o Brasileiro
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            while (rs.next()) {
                
                // Formatação da Data
                java.sql.Date dataSQL = rs.getDate("data_venda");
                String dataFormatada = (dataSQL != null) ? sdf.format(dataSQL) : "Sem Data";
                
                // Formatação do Preço (Decimal para Financeiro)
                double valorTotal = rs.getDouble("valor_total");
                String valorFormatado = String.format("%.2f", valorTotal).replace(".", ",");

                modeloTabela.addRow(new Object[]{
                    rs.getInt("id_venda"),
                    rs.getObject("id_cliente") != null ? rs.getInt("id_cliente") : "Não Informado",
                    dataFormatada,
                    valorFormatado
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao carregar vendas: " + ex.getMessage());
        }

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        btnNovaVenda.addActionListener(e -> {
            new TelaRegistroVenda(modeloTabela).setVisible(true);
        });

        painelCentral.revalidate();
        painelCentral.repaint();
    }

    private JButton criarBotaoMenu(String texto) {
        JButton botao = new JButton(texto);
        botao.setForeground(Color.WHITE);
        botao.setBackground(new Color(0, 0, 153));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        return botao;
    }
}