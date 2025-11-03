package view;

import dao.UsuarioDAO;
import dao.EmailService;
import model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RecuperarSenhaView extends JDialog {
    
    private JTextField emailField;
    private UsuarioDAO usuarioDAO;
    
    public RecuperarSenhaView(JFrame parent) {
        super(parent, "Recuperar Senha", true);
        
        this.usuarioDAO = new UsuarioDAO();
        
        setSize(400, 250);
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
        JLabel tituloLabel = new JLabel("Recuperar Senha");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 18));
        tituloLabel.setForeground(new Color(60, 120, 40));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painel.add(tituloLabel, gbc);
        
        gbc.gridwidth = 1;
        
        // Instruções
        JLabel instrucoes = new JLabel("Digite seu email:");
        instrucoes.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        painel.add(instrucoes, gbc);
        
        gbc.gridwidth = 1;
        
        // Email
        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(new JLabel("Email:"), gbc);
        emailField = new JTextField(20);
        emailField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(emailField, gbc);
        
        // Mensagem informativa
        JLabel msgInfo = new JLabel("<html>Uma senha temporária será<br/>enviada para seu email</html>");
        msgInfo.setFont(new Font("Arial", Font.PLAIN, 10));
        msgInfo.setForeground(new Color(100, 100, 100));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        painel.add(msgInfo, gbc);
        
        gbc.gridwidth = 1;
        
        // Botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setBackground(new Color(220, 240, 200));
        
        JButton btnEnviar = new JButton("📧 Enviar Email");
        btnEnviar.setBackground(new Color(200, 230, 180));
        btnEnviar.setForeground(new Color(60, 120, 40));
        btnEnviar.addActionListener(e -> recuperarSenha());
        painelBotoes.add(btnEnviar);
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(220, 220, 220));
        btnCancelar.addActionListener(e -> dispose());
        painelBotoes.add(btnCancelar);
        
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);
        
        add(painel);
        setVisible(true);
    }
    
    /**
     * Executa o processo de recuperação de senha com envio de email
     */
    private void recuperarSenha() {
        String email = emailField.getText();
        
        // Validação 1: Email vazio
        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Digite seu email!", 
                    "Aviso", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Validação 2: Email válido
        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, 
                    "Email inválido!", 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Buscar usuário por email
        Usuario usuario = usuarioDAO.buscarPorEmail(email);
        
        // Validação 3: Email não encontrado
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, 
                    "Email não encontrado no sistema!", 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Gerar senha temporária
        String senhaTemporaria = gerarToken();
        
        // 🆕 ENVIAR EMAIL COM JAVAMAIL!
        System.out.println("Enviando email para: " + email);
        boolean emailEnviado = EmailService.enviarEmailRecuperacaoSenha(
            email, 
            usuario.getNome(), 
            senhaTemporaria
        );
        
        if (emailEnviado) {
            // ✅ Email enviado com sucesso
			/*
			 * JOptionPane.showMessageDialog(this, "✅ Email enviado com sucesso!\n\n" +
			 * "Verifique sua caixa de entrada: " + email +
			 * "\n\nUse a senha temporária recebida para fazer login.", "Sucesso",
			 * JOptionPane.INFORMATION_MESSAGE);
			 */
            // Atualizar senha no banco de dados
            usuarioDAO.atualizarSenha(usuario.getId(), senhaTemporaria);
            System.out.println("Senha temporária salva no banco de dados");
            
            // Fechar dialog
            dispose();
        } else {
            //  Erro ao enviar email
            JOptionPane.showMessageDialog(this, 
                    "❌ Erro ao enviar email.\n\n" +
                    "Verifique:\n" +
                    "• Sua conexão com a internet\n" +
                    "• Se as credenciais do Gmail estão corretas\n" +
                    "• Se a senha de aplicativo não expirou\n\n" +
                    "Tente novamente mais tarde.",
                    "Erro no Envio", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Gera uma token/senha temporária aleatória
     * @return string aleatória de 8 caracteres
     */
    private String gerarToken() {
        Random random = new Random();
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder token = new StringBuilder();
        
        for (int i = 0; i < 8; i++) {
            token.append(caracteres.charAt(random.nextInt(caracteres.length())));
        }
        
        return token.toString();
    }
}