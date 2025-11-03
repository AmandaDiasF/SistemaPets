package view;

import dao.UsuarioDAO;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class CadastroUsuarioView extends JDialog {
    
    private JTextField nomeField;
    private JTextField emailField;
    private JPasswordField senhaField;
    private JPasswordField confirmaSenhaField;
    
    public CadastroUsuarioView(JFrame parent) {
        super(parent, "Cadastro de Usuário", true);
        
        setSize(400, 350);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        // Painel principal com cor pastel
        JPanel painel = new JPanel();
        painel.setBackground(new Color(220, 240, 200)); // Verde pastel
        painel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        JLabel tituloLabel = new JLabel("Criar Conta");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 18));
        tituloLabel.setForeground(new Color(60, 120, 40));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painel.add(tituloLabel, gbc);
        
        gbc.gridwidth = 1;
        
        // Nome
        gbc.gridx = 0;
        gbc.gridy = 1;
        painel.add(new JLabel("Nome Completo:"), gbc);
        nomeField = new JTextField(20);
        nomeField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(nomeField, gbc);
        
        // Email
        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(new JLabel("Email:"), gbc);
        emailField = new JTextField(20);
        emailField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(emailField, gbc);
        
        // Senha
        gbc.gridx = 0;
        gbc.gridy = 3;
        painel.add(new JLabel("Senha:"), gbc);
        senhaField = new JPasswordField(20);
        senhaField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(senhaField, gbc);
        
        // Confirmar Senha
        gbc.gridx = 0;
        gbc.gridy = 4;
        painel.add(new JLabel("Confirmar Senha:"), gbc);
        confirmaSenhaField = new JPasswordField(20);
        confirmaSenhaField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(confirmaSenhaField, gbc);
        
        // Botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setBackground(new Color(220, 240, 200));
        
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBackground(new Color(200, 230, 180));
        btnCadastrar.setForeground(new Color(60, 120, 40));
        btnCadastrar.addActionListener(e -> realizarCadastro());
        painelBotoes.add(btnCadastrar);
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(220, 220, 220));
        btnCancelar.addActionListener(e -> dispose());
        painelBotoes.add(btnCancelar);
        
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);
        
        add(painel);
        setVisible(true);
    }
    
    private void realizarCadastro() {
        String nome = nomeField.getText();
        String email = emailField.getText();
        String senha = new String(senhaField.getPassword());
        String confirmaSenha = new String(confirmaSenhaField.getPassword());
        
        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!senha.equals(confirmaSenha)) {
            JOptionPane.showMessageDialog(this, "As senhas não correspondem!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Email inválido!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Verificar se email já existe
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        if (usuarioDAO.buscarPorEmail(email) != null) {
            JOptionPane.showMessageDialog(this, "Email já cadastrado!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Criar novo usuário
        Usuario novoUsuario = new Usuario(0, nome, email, senha);
        
        if (usuarioDAO.inserir(novoUsuario)) {
            JOptionPane.showMessageDialog(this, "Cadastro realizado com sucesso!\nAgora faça o login.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao realizar cadastro!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
