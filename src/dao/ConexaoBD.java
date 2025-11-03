package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoBD {
    private static Connection conexao;
    
    // Configurações de conexão
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_pets_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    public static Connection getConexao() {
        if (conexao == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexao = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexão com banco de dados estabelecida!");
            } catch (Exception e) {
                System.out.println("Erro ao conectar ao banco: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return conexao;
    }
    
    public static void fecharConexao() {
        if (conexao != null) {
            try {
                conexao.close();
                conexao = null;
                System.out.println("Conexão fechada!");
            } catch (Exception e) {
                System.out.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}
