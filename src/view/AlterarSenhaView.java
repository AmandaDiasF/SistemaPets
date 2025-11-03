package view;

import dao.UsuarioDAO;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class AlterarSenhaView extends JDialog {
    
    private JPasswordField senhaAtualField;
    private JPasswordField novaSenhaField;
    private JPasswordField confirmaSenhaField;
    private Usuario usuario;
    private UsuarioDAO usuarioDAO;
    
    public AlterarSenhaView(JFrame parent, Usuario usuario) {
        super(parent, "Alterar Senha", true);
        
        this.usuario = usuario;
        this.usuarioDAO = new UsuarioDAO();
        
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
        JLabel tituloLabel = new JLabel("Alterar Senha");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 18));
        tituloLabel.setForeground(new Color(60, 120, 40));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painel.add(tituloLabel, gbc);
        
        gbc.gridwidth = 1;
        
        // Senha Atual
        gbc.gridx = 0;
        gbc.gridy = 1;
        painel.add(new JLabel("Senha Atual:"), gbc);
        senhaAtualField = new JPasswordField(20);
        senhaAtualField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(senhaAtualField, gbc);
        
        // Nova Senha
        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(new JLabel("Nova Senha:"), gbc);
        novaSenhaField = new JPasswordField(20);
        novaSenhaField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(novaSenhaField, gbc);
        
        // Confirmar Nova Senha
        gbc.gridx = 0;
        gbc.gridy = 3;
        painel.add(new JLabel("Confirmar Senha:"), gbc);
        confirmaSenhaField = new JPasswordField(20);
        confirmaSenhaField.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(confirmaSenhaField, gbc);
        
        // Botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setBackground(new Color(220, 240, 200));
        
        JButton btnAlterar = new JButton("Alterar");
        btnAlterar.setBackground(new Color(200, 230, 180));
        btnAlterar.setForeground(new Color(60, 120, 40));
        btnAlterar.addActionListener(e -> alterarSenha());
        painelBotoes.add(btnAlterar);
        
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
    
    private void alterarSenha() {
        String senhaAtual = new String(senhaAtualField.getPassword());
        String novaSenha = new String(novaSenhaField.getPassword());
        String confirmaSenha = new String(confirmaSenhaField.getPassword());
        
        // Validações
        if (senhaAtual.isEmpty() || novaSenha.isEmpty() || confirmaSenha.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Preencha todos os campos!", 
                    "Aviso", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Verificar se a senha atual está correta
        if (!senhaAtual.equals(usuario.getSenha())) {
            JOptionPane.showMessageDialog(this, 
                    "Senha atual incorreta!", 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            senhaAtualField.setText("");
            return;
        }
        
        // Verificar se as novas senhas correspondem
        if (!novaSenha.equals(confirmaSenha)) {
            JOptionPane.showMessageDialog(this, 
                    "As novas senhas não correspondem!", 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            novaSenhaField.setText("");
            confirmaSenhaField.setText("");
            return;
        }
        
        // Verificar se a nova senha é igual à atual
        if (novaSenha.equals(senhaAtual)) {
            JOptionPane.showMessageDialog(this, 
                    "A nova senha não pode ser igual à atual!", 
                    "Aviso", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Verificar comprimento mínimo da senha
        if (novaSenha.length() < 6) {
            JOptionPane.showMessageDialog(this, 
                    "A nova senha deve ter no mínimo 6 caracteres!", 
                    "Aviso", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Atualizar a senha no banco
        if (usuarioDAO.atualizarSenha(usuario.getId(), novaSenha)) {
            // Atualizar a senha do objeto usuário em memória
            usuario.setSenha(novaSenha);
            
            JOptionPane.showMessageDialog(this, 
                    "Senha alterada com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                    "Erro ao alterar a senha. Tente novamente.", 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}