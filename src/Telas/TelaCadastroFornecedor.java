package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import Model.ConexaoDB;

public class TelaCadastroFornecedor extends JFrame {

    public TelaCadastroFornecedor(DefaultTableModel modeloTabela) {
        setTitle("Cadastrar Fornecedor");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // ID - Desabilitado (Gerado automaticamente pelo MySQL)
        JLabel lblId = new JLabel("ID Fornecedor (Auto):");
        lblId.setBounds(30, 20, 150, 25);
        add(lblId);
        
        JTextField txtId = new JTextField();
        txtId.setBounds(150, 20, 100, 25);
        txtId.setEnabled(false); // Bloqueia a edição
        add(txtId);

        // Nome
        JLabel lblNome = new JLabel("Nome Empresa:");
        lblNome.setBounds(30, 60, 150, 25);
        add(lblNome);
        
        JTextField txtNome = new JTextField();
        txtNome.setBounds(150, 60, 250, 25);
        add(txtNome);

        // CNPJ
        JLabel lblCnpj = new JLabel("CNPJ:");
        lblCnpj.setBounds(30, 100, 150, 25);
        add(lblCnpj);
        
        JTextField txtCnpj = new JTextField();
        txtCnpj.setBounds(150, 100, 250, 25);
        add(txtCnpj);

        // E-mail
        JLabel lblEmail = new JLabel("E-mail:");
        lblEmail.setBounds(30, 140, 150, 25);
        add(lblEmail);
        
        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(150, 140, 250, 25);
        add(txtEmail);

        // Endereço
        JLabel lblEndereco = new JLabel("Endereço:");
        lblEndereco.setBounds(30, 180, 150, 25);
        add(lblEndereco);
        
        JTextField txtEndereco = new JTextField();
        txtEndereco.setBounds(150, 180, 250, 25);
        add(txtEndereco);

        // Telefone
        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(30, 220, 150, 25);
        add(lblTelefone);
        
        JTextField txtTelefone = new JTextField();
        txtTelefone.setBounds(150, 220, 250, 25);
        add(txtTelefone);

        // Botão Salvar
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(255, 102, 0));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setBounds(150, 280, 100, 35);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> {
            
            // Validação de Campos Vazios
            if(txtNome.getText().isEmpty() || txtCnpj.getText().isEmpty() || txtEmail.getText().isEmpty() || txtEndereco.getText().isEmpty() || txtTelefone.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Todos os campos devem ser preenchidos.");
                return;
            }

            // Validação por Expressões Regulares (Regex)
            // Nomes de empresas (Razão Social) costumam ter letras, números, espaços e símbolos como . - &
            boolean nomeValido = txtNome.getText().matches("[a-zA-ZÀ-ÿ0-9\\s\\.\\-\\&]+");
            
            // Valida a máscara XX.XXX.XXX/XXXX-XX
            boolean cnpjValido = txtCnpj.getText().matches("[0-9]{2}\\.[0-9]{3}\\.[0-9]{3}/[0-9]{4}-[0-9]{2}");
            
            // Valida os formatos nome@dominio.com ou nome@dominio.com.br
            boolean emailValido = txtEmail.getText().matches("\\w+@\\w+\\.\\w{2,3}|\\w+@\\w+\\.\\w{2,3}\\.\\w{2,3}");
            
            // Valida a máscara (xx)xxxxx-xxxx ou (xx)xxxx-xxxx
            boolean telefoneValido = txtTelefone.getText().matches("\\([0-9]{2}\\)[0-9]{4,5}[-][0-9]{4}"); 

            // Teste Condicional das Validações
            if (!nomeValido) {
                JOptionPane.showMessageDialog(null, "Nome de empresa inválido. Verifique os caracteres digitados.");
            } else if (!cnpjValido) {
                JOptionPane.showMessageDialog(null, "O CNPJ precisa estar no formato XX.XXX.XXX/XXXX-XX");
            } else if (!emailValido) {
                JOptionPane.showMessageDialog(null, "Email deve ser no formato nome@dominio.com ou nome@dominio.com.br");
            } else if (!telefoneValido) {
                JOptionPane.showMessageDialog(null, "Telefone precisa ser no formato (xx)xxxxx-xxxx");
            } else {
                
                // Inserção no Banco de Dados com todas as colunas
                String sql = "INSERT INTO fornecedores (nome_fornecedor, cnpj_fornecedor, email_fornecedor, endereco_fornecedor, telefone_fornecedor) VALUES (?, ?, ?, ?, ?)";

                try (Connection conn = ConexaoDB.conectar();
                     PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                    // Parametrização dos dados (Prevenção de SQL Injection)
                    stmt.setString(1, txtNome.getText());
                    stmt.setString(2, txtCnpj.getText());
                    stmt.setString(3, txtEmail.getText());
                    stmt.setString(4, txtEndereco.getText());
                    stmt.setString(5, txtTelefone.getText());
                    
                    stmt.executeUpdate();

                    // Recupera o ID gerado automaticamente pelo AUTO_INCREMENT do MySQL
                    ResultSet rs = stmt.getGeneratedKeys();
                    int fornecedorId = 0;
                    if (rs.next()) {
                        fornecedorId = rs.getInt(1);
                    }

                    // Atualização visual do Dashboard
                    modeloTabela.addRow(new Object[]{
                        fornecedorId, 
                        txtNome.getText(), 
                        txtCnpj.getText(), 
                        txtEmail.getText(), 
                        txtEndereco.getText(), 
                        txtTelefone.getText()
                    });

                    JOptionPane.showMessageDialog(null, "Fornecedor salvo com sucesso! ID: " + fornecedorId);
                    dispose();

                } catch (SQLException ex) {
                    // Tratamento de exceção para CNPJ duplicado devido à constraint UNIQUE
                    if (ex.getMessage().contains("Duplicate entry")) {
                        JOptionPane.showMessageDialog(null, "Erro: Este CNPJ já está cadastrado no sistema!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Erro ao salvar no banco de dados: " + ex.getMessage());
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Erro inesperado: " + ex.getMessage());
                }
            }
        });
    }
}