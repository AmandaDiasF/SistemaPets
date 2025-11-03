package view;

import dao.UsuarioDAO;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    
    private JTextField emailField;
    private JPasswordField senhaField;
    private JButton loginButton;
    private JButton cadastroButton;
    private JButton recuperarButton;
    private Usuario usuarioLogado;
    
    public LoginView() {
        setTitle("Sistema de Gerenciamento de Pets - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Painel principal com cor pastel
        JPanel painel = new JPanel();
        painel.setBackground(new Color(220, 240, 200)); // Verde pastel claro
        painel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        JLabel tituloLabel = new JLabel("Bem-vindo!");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(new Color(100, 150, 80)); // Verde mais escuro
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painel.add(tituloLabel, gbc);
        
        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        painel.add(emailLabel, gbc);
        
        emailField = new JTextField(20);
        emailField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(emailField, gbc);
        
        // Senha
        JLabel senhaLabel = new JLabel("Senha:");
        senhaLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(senhaLabel, gbc);
        
        senhaField = new JPasswordField(20);
        senhaField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(senhaField, gbc);
        
        // Botões
        loginButton = new JButton("Entrar");
        loginButton.setBackground(new Color(200, 230, 180)); // Verde pastel
        loginButton.setForeground(new Color(60, 120, 40)); // Verde escuro
        loginButton.setFont(new Font("Arial", Font.BOLD, 12));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        painel.add(loginButton, gbc);
        
        // Painel de botões adicionais
        JPanel botoesPainel = new JPanel();
        botoesPainel.setBackground(new Color(220, 240, 200));
        
        cadastroButton = new JButton("Cadastro");
        cadastroButton.setBackground(new Color(255, 230, 150)); // Amarelo pastel
        cadastroButton.setForeground(new Color(200, 150, 0));
        cadastroButton.setFont(new Font("Arial", Font.BOLD, 10));
        botoesPainel.add(cadastroButton);
        
        recuperarButton = new JButton("Esqueci a Senha");
        recuperarButton.setBackground(new Color(255, 240, 200)); // Amarelo mais claro
        recuperarButton.setForeground(new Color(200, 150, 0));
        recuperarButton.setFont(new Font("Arial", Font.BOLD, 10));
        botoesPainel.add(recuperarButton);
        
        gbc.gridy = 4;
        painel.add(botoesPainel, gbc);
        
        // Event listeners
        loginButton.addActionListener(e -> realizarLogin());
        cadastroButton.addActionListener(e -> abrirCadastro());
        recuperarButton.addActionListener(e -> abrirRecuperarSenha());
        
        add(painel);
        setVisible(true);
    }
    
    private void realizarLogin() {
        String email = emailField.getText();
        String senha = new String(senhaField.getPassword());
        
        if (email.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        usuarioLogado = usuarioDAO.buscarPorEmailESenha(email, senha);
        
        if (usuarioLogado != null) {
            JOptionPane.showMessageDialog(this, "Login realizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            // Abrir janela principal
            new PetListView(usuarioLogado);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Email ou senha incorretos!", "Erro", JOptionPane.ERROR_MESSAGE);
            senhaField.setText("");
        }
    }
    
    private void abrirCadastro() {
        new CadastroUsuarioView(this);
    }
    
    private void abrirRecuperarSenha() {
        new RecuperarSenhaView(this);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginView::new);
    }
}
