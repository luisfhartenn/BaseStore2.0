package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import Model.ConexaoDB;

public class TelaCadastroProduto extends JFrame {

    public TelaCadastroProduto(DefaultTableModel modeloTabela) {
        setTitle("Cadastrar Produto");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // ID do Produto - Desabilitado (o Banco de Dados vai gerar)
        JLabel lblId = new JLabel("ID do Produto (Auto):");
        lblId.setBounds(30, 30, 150, 25);
        add(lblId);

        JTextField txtId = new JTextField();
        txtId.setBounds(180, 30, 100, 25);
        txtId.setEnabled(false); // Impede o usuário de digitar aqui
        add(txtId);

        // Nome do Produto
        JLabel lblNome = new JLabel("Nome do Produto:");
        lblNome.setBounds(30, 70, 150, 25);
        add(lblNome);

        JTextField txtNome = new JTextField();
        txtNome.setBounds(180, 70, 200, 25);
        add(txtNome);

        // Preço
        JLabel lblPreco = new JLabel("Preço (R$):");
        lblPreco.setBounds(30, 110, 150, 25);
        add(lblPreco);

        JTextField txtPreco = new JTextField();
        txtPreco.setBounds(180, 110, 100, 25);
        add(txtPreco);

        // ID do Fornecedor
        JLabel lblFornecedor = new JLabel("ID do Fornecedor:");
        lblFornecedor.setBounds(30, 150, 150, 25);
        add(lblFornecedor);

        JTextField txtFornecedor = new JTextField();
        txtFornecedor.setBounds(180, 150, 100, 25);
        add(txtFornecedor);

        // Botão Salvar
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(255, 102, 0));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setBounds(150, 220, 100, 35);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> {
            
            // 1. Validação de Campos Vazios
            if (txtNome.getText().isEmpty() || txtPreco.getText().isEmpty() || txtFornecedor.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Todos os campos devem ser preenchidos.");
                return; // Interrompe a execução se faltar algum dado
            }

            // 2. Validação por Expressões Regulares (Regex)
            // Aceita letras, acentos, números, espaços e símbolos como . - %
            boolean nomeValido = txtNome.getText().matches("[a-zA-ZÀ-ÿ0-9\\s\\.\\-\\%]+");
            
            // Valida números com ponto ou vírgula opcional e até 2 casas decimais (ex: 99.99 ou 150)
            boolean precoFormatoValido = txtPreco.getText().matches("[0-9]+([.,][0-9]{1,2})?");
            
            // Valida se o ID do fornecedor contém apenas números (inteiros)
            boolean fornecedorValido = txtFornecedor.getText().matches("[0-9]+");

            // 3. Teste Condicional das Validações (Formato e Valor)
            if (!nomeValido) {
                JOptionPane.showMessageDialog(null, "Nome do produto inválido. Verifique os caracteres digitados.");
            } else if (!precoFormatoValido) {
                JOptionPane.showMessageDialog(null, "Preço com formato inválido. Digite um valor numérico (ex: 99.90).");
            } else if (Double.parseDouble(txtPreco.getText().replace(",", ".")) < 0.05) {
                // NOVA VALIDAÇÃO: Bloqueia valores zerados ou menores que 5 centavos
                JOptionPane.showMessageDialog(null, "O preço do produto não pode ser zerado. O valor mínimo aceito é R$ 0.05.");
            } else if (!fornecedorValido) {
                JOptionPane.showMessageDialog(null, "ID do Fornecedor inválido. Digite apenas números inteiros.");
            } else {
                
                // 4. Inserção no Banco de Dados via PreparedStatement
                String sql = "INSERT INTO produtos (nome_produto, preco, id_fornecedor) VALUES (?, ?, ?)";

                try (Connection conn = ConexaoDB.conectar();
                     PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                    stmt.setString(1, txtNome.getText());
                    // Substitui a vírgula por ponto para que o MySQL compreenda o formato decimal americano
                    stmt.setDouble(2, Double.parseDouble(txtPreco.getText().replace(",", ".")));
                    stmt.setInt(3, Integer.parseInt(txtFornecedor.getText())); 

                    // Executa a inserção no banco
                    stmt.executeUpdate();

                    // Recupera o ID gerado automaticamente pelo AUTO_INCREMENT
                    ResultSet rs = stmt.getGeneratedKeys();
                    int idGerado = 0;
                    if (rs.next()) {
                        idGerado = rs.getInt(1);
                    }

                    // Atualiza a tabela do Dashboard visualmente
                    modeloTabela.addRow(new Object[]{
                        idGerado, 
                        txtNome.getText(), 
                        Double.parseDouble(txtPreco.getText().replace(",", "."))
                    });

                    JOptionPane.showMessageDialog(null, "Produto salvo com sucesso no Banco de Dados! ID: " + idGerado);
                    dispose(); // Fecha a tela de cadastro após o sucesso

                } catch (Exception ex) {
                    // Tratamento de erros gerais de banco de dados
                    if (ex.getMessage().contains("a foreign key constraint fails")) {
                        JOptionPane.showMessageDialog(null, "Erro: O ID do fornecedor informado não está cadastrado no banco de dados.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Erro ao salvar no banco: " + ex.getMessage());
                    }
                }
            }
        });
    }
}