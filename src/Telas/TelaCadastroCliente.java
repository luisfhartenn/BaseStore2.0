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

public class TelaCadastroCliente extends JFrame {

    public TelaCadastroCliente(DefaultTableModel modeloTabela) {
        setTitle("Cadastrar Cliente");
        setSize(450, 400); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // ID - Desabilitado (Gerado automaticamente pelo MySQL)
        JLabel lblId = new JLabel("ID do Cliente (Auto):");
        lblId.setBounds(30, 20, 150, 25);
        add(lblId);
        
        JTextField txtId = new JTextField();
        txtId.setBounds(150, 20, 100, 25);
        txtId.setEnabled(false); // Bloqueia a edição
        add(txtId);

        // Nome
        JLabel lblNome = new JLabel("Nome Completo:");
        lblNome.setBounds(30, 60, 150, 25);
        add(lblNome);
        
        JTextField txtNome = new JTextField();
        txtNome.setBounds(150, 60, 250, 25);
        add(txtNome);

        // CPF
        JLabel lblCpf = new JLabel("CPF:");
        lblCpf.setBounds(30, 100, 150, 25);
        add(lblCpf);
        
        JTextField txtCpf = new JTextField();
        txtCpf.setBounds(150, 100, 250, 25);
        add(txtCpf);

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
            if(txtNome.getText().isEmpty() || txtCpf.getText().isEmpty() || txtEmail.getText().isEmpty() || txtEndereco.getText().isEmpty() || txtTelefone.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Todos os campos devem ser preenchidos.");
                return; // Interrompe o processo se faltar dados
            }
            
            // Validação por Expressões Regulares (Regex)
            // Valida letras, acentos e espaços no nome
            boolean nomeValido = txtNome.getText().matches("[a-zA-ZÀ-ÿ\\s]+"); 
            
            // Valida a máscara xxx.xxx.xxx-xx
            boolean cpfValido = txtCpf.getText().matches("[0-9]{3}[.][0-9]{3}[.][0-9]{3}[-][0-9]{2}"); 
            
            // Valida os formatos nome@dominio.com ou nome@dominio.com.br
            boolean emailValido = txtEmail.getText().matches("\\w+@\\w+\\.\\w{2,3}|\\w+@\\w+\\.\\w{2,3}\\.\\w{2,3}");
            
            // Valida a máscara (xx)xxxxx-xxxx ou (xx)xxxx-xxxx
            boolean telefoneValido = txtTelefone.getText().matches("\\([0-9]{2}\\)[0-9]{4,5}[-][0-9]{4}"); 
            
            // Teste Condicional das Validações
            if (!nomeValido) {
                JOptionPane.showMessageDialog(null, "Nome inválido. O campo deve conter apenas letras.");
            } else if (!cpfValido) {
                JOptionPane.showMessageDialog(null, "Cpf precisa ser no formato xxx.xxx.xxx-xx");
            } else if (!emailValido) {
                JOptionPane.showMessageDialog(null, "Email deve ser no formato nome@dominio.com ou nome@dominio.com.br");
            } else if (!telefoneValido) {
                JOptionPane.showMessageDialog(null, "Telefone precisa ser no formato (xx)xxxxx-xxxx");
            } else {
                
                // Se TODAS as validações forem verdadeiras (true), inicia-se a inserção no Banco de Dados
                String sqlCliente = "INSERT INTO clientes (nome_cliente, email_cliente, cpf_cliente) VALUES (?, ?, ?)";
                String sqlEndereco = "INSERT INTO endereco_clientes (rua, id_cliente) VALUES (?, ?)";
                String sqlTelefone = "INSERT INTO telefone_clientes (num_telef, id_cliente) VALUES (?, ?)";

                Connection conn = null;
                try {
                    conn = ConexaoDB.conectar();
                    // Desativar o autocommit garante a atomicidade: ou salva em todas as tabelas, ou em nenhuma
                    conn.setAutoCommit(false); 

                    // Insere na tabela Clientes
                    PreparedStatement stmtCliente = conn.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS);
                    stmtCliente.setString(1, txtNome.getText());
                    stmtCliente.setString(2, txtEmail.getText());
                    stmtCliente.setString(3, txtCpf.getText());
                    stmtCliente.executeUpdate();

                    // Pega o ID gerado pelo AUTO_INCREMENT
                    ResultSet rs = stmtCliente.getGeneratedKeys();
                    int clienteId = 0;
                    if (rs.next()) {
                        clienteId = rs.getInt(1);
                    }

                    // Insere na tabela de Endereço vinculada ao ID do Cliente
                    PreparedStatement stmtEnd = conn.prepareStatement(sqlEndereco);
                    stmtEnd.setString(1, txtEndereco.getText());
                    stmtEnd.setInt(2, clienteId);
                    stmtEnd.executeUpdate();

                    // Insere na tabela de Telefone vinculada ao ID do Cliente
                    PreparedStatement stmtTel = conn.prepareStatement(sqlTelefone);
                    stmtTel.setString(1, txtTelefone.getText());
                    stmtTel.setInt(2, clienteId);
                    stmtTel.executeUpdate();

                    // Confirma a transação 
                    conn.commit(); 
                    
                    // Atualiza a interface gráfica do Dashboard com o ID real
                    modeloTabela.addRow(new Object[]{clienteId, txtNome.getText(), txtCpf.getText(), txtEmail.getText(), txtEndereco.getText(), txtTelefone.getText()});
                    
                    JOptionPane.showMessageDialog(null, "Cliente e dados de contato salvos com sucesso! ID: " + clienteId);
                    dispose();

                } catch (Exception ex) {
                    // Em caso de qualquer falha, o rollback desfaz as inserções parciais protegendo a integridade do banco
                    if (conn != null) {
                        try { 
                            conn.rollback(); 
                        } catch (SQLException ex2) {
                            System.err.println("Erro ao realizar o rollback: " + ex2.getMessage());
                        } 
                    }
                    JOptionPane.showMessageDialog(null, "Erro ao salvar cliente: " + ex.getMessage());
                } finally {
                    // Fechamento de conexão obrigatório para não sobrecarregar o servidor
                    if (conn != null) {
                        try { 
                            conn.close(); 
                        } catch (SQLException ex3) {
                            System.err.println("Erro ao fechar a conexão: " + ex3.getMessage());
                        }
                    }
                }
            }
        });
    }
}