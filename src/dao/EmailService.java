package dao;

public class EmailService {

    /**
     * Simula o envio de email de recuperação de senha.
     * Apenas mostra mensagem e retorna true, sem integração real com SMTP/JavaMail.
     *
     * @param emailDestino     - Email do usuário que solicitou a recuperação
     * @param nomeUsuario      - Nome do usuário
     * @param senhaTemporaria  - Senha temporária gerada
     * @return sempre true, pois não tenta enviar e-mail real
     */
    public static boolean enviarEmailRecuperacaoSenha(String emailDestino, String nomeUsuario, String senhaTemporaria) {
        javax.swing.JOptionPane.showMessageDialog(null,
            "O sistema de envio de email está INDISPONÍVEL no momento.\n\n"
            + "Sua nova senha temporária foi gerada com sucesso!\n\n"
            + "SENHA TEMPORÁRIA: " + senhaTemporaria + "\n\n"
            + "Use essa senha para acessar o sistema e altere sua senha assim que possível.\n",
            "Recuperação de Senha",
            javax.swing.JOptionPane.INFORMATION_MESSAGE
        );

        System.out.println("====== Sistema de Email Indisponível ======");
        System.out.println("Email: " + emailDestino);
        System.out.println("Usuário: " + nomeUsuario);
        System.out.println("Senha temporária: " + senhaTemporaria);
        System.out.println("===========================================");

        return true;
    }

    public static boolean testarConexaoSMTP() {
        System.out.println("Teste de conexão SMTP SIMULADO - sistema inativo.");
        return false;
    }
}
