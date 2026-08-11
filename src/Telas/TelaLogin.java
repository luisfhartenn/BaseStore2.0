package Telas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JFrame {

    private JTextField txtEmail;
    private JPasswordField passSenha;
    private JButton btEntrar;
    private JCheckBox cbLembrar;
    private JButton btEsqueceu;
    private JButton btPrimeiroAcesso;

    public TelaLogin() {
        // Configurações da Janela Principal
        setTitle("BaseStore - Login");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centraliza na tela
        setLayout(null); 
        getContentPane().setBackground(new Color(240, 240, 240)); // Fundo cinza claro

        // Painel Azul (Caixa de Login central)
        JPanel painelLogin = new JPanel();
        painelLogin.setBounds(200, 80, 400, 420);
        painelLogin.setBackground(new Color(0, 0, 153)); // Azul escuro
        painelLogin.setLayout(null);
        add(painelLogin);

        // Título "BaseStore"
        JLabel lblBaseStore = new JLabel("BaseStore", SwingConstants.CENTER);
        lblBaseStore.setOpaque(true);
        lblBaseStore.setBackground(Color.WHITE);
        lblBaseStore.setForeground(new Color(255, 102, 0)); // Laranja
        lblBaseStore.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblBaseStore.setBounds(50, 30, 300, 50);
        painelLogin.add(lblBaseStore);

        // Textos e Campos de Entrada
        JLabel lblAcesse = new JLabel("Acesse sua conta");
        lblAcesse.setForeground(Color.WHITE);
        lblAcesse.setBounds(50, 100, 300, 20);
        painelLogin.add(lblAcesse);

        JLabel lblEmail = new JLabel("E-MAIL CADASTRADO:");
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(50, 130, 300, 20);
        painelLogin.add(lblEmail);

        txtEmail = new JTextField("admin@basestore.com"); // Preenchido para facilitar os testes
        txtEmail.setBounds(50, 150, 300, 30);
        painelLogin.add(txtEmail);

        JLabel lblSenha = new JLabel("SENHA:");
        lblSenha.setForeground(Color.WHITE);
        lblSenha.setBounds(50, 190, 300, 20);
        painelLogin.add(lblSenha);

        passSenha = new JPasswordField("1234"); // Preenchido para facilitar os testes
        passSenha.setBounds(50, 210, 300, 30);
        painelLogin.add(passSenha);

        // Checkbox e Botões Auxiliares
        cbLembrar = new JCheckBox("Lembrar-me");
        cbLembrar.setForeground(Color.WHITE);
        cbLembrar.setBackground(new Color(0, 0, 153));
        cbLembrar.setBounds(45, 250, 120, 20);
        painelLogin.add(cbLembrar);

        btEsqueceu = new JButton("Esqueceu a senha?");
        btEsqueceu.setForeground(Color.WHITE);
        btEsqueceu.setBackground(new Color(0, 0, 153));
        btEsqueceu.setBorderPainted(false);
        btEsqueceu.setContentAreaFilled(false);
        btEsqueceu.setBounds(180, 250, 170, 20);
        painelLogin.add(btEsqueceu);

        // Botão de Entrar
        btEntrar = new JButton("Entrar");
        btEntrar.setBackground(new Color(255, 102, 0));
        btEntrar.setForeground(Color.WHITE);
        btEntrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btEntrar.setBounds(50, 290, 300, 40);
        painelLogin.add(btEntrar);
        
        // UX: Permite que o usuário faça login apertando a tecla "Enter"
        getRootPane().setDefaultButton(btEntrar);
        
        btPrimeiroAcesso = new JButton("Primeiro acesso?");
        btPrimeiroAcesso.setForeground(Color.WHITE);
        btPrimeiroAcesso.setContentAreaFilled(false);
        btPrimeiroAcesso.setBorderPainted(false);
        btPrimeiroAcesso.setBounds(100, 340, 200, 20);
        painelLogin.add(btPrimeiroAcesso);

        // Ação do Botão Entrar com Validações de Segurança
        btEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String emailDigitado = txtEmail.getText();
                char[] senhaDigitada = passSenha.getPassword();
                
                // Validação de Campos Vazios
                if (emailDigitado.isEmpty() || senhaDigitada.length == 0) {
                    JOptionPane.showMessageDialog(null, "Preencha o e-mail e a senha para acessar o sistema.");
                    return;
                }

                // Validação de Formato (Evita processamento desnecessário se não for um e-mail válido)
                if (!emailDigitado.matches("\\w+@\\w+\\.\\w{2,3}|\\w+@\\w+\\.\\w{2,3}\\.\\w{2,3}")) {
                    JOptionPane.showMessageDialog(null, "O formato do e-mail inserido é inválido.");
                    return;
                }

                // Verificação de Credenciais (Simulação de Autenticação)               
                if (emailDigitado.equals("admin@basestore.com") && new String(senhaDigitada).equals("1234")) {
                    JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
                    
                    // Chama a tela Dashboard e fecha o Login
                    TelaDashboard dashboard = new TelaDashboard();
                    dashboard.setVisible(true);
                    dispose(); 
                } else {
                    JOptionPane.showMessageDialog(null, "Credenciais inválidas. Verifique seu e-mail e senha.");
                }
            }
        });
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}