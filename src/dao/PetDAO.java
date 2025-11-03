package dao;

import model.Pet;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PetDAO {
    
    private Connection conexao;
    
    public PetDAO() {
        this.conexao = ConexaoBD.getConexao();
    }
    
    // Inserir novo pet
    public boolean inserir(Pet pet) {
        String sql = "INSERT INTO pets (usuario_id, nome, data_nascimento, raca, sexo, castrado, vacinacao, pronto_adocao) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, pet.getUsuarioId());
            ps.setString(2, pet.getNome());
            ps.setString(3, pet.getDataNascimento().toString());
            ps.setString(4, pet.getRaca());
            ps.setString(5, pet.getSexo());
            ps.setBoolean(6, pet.isCastrado());
            ps.setString(7, pet.getVacinacao());
            ps.setBoolean(8, pet.isProntoAdocao());
            
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Atualizar pet
    public boolean atualizar(Pet pet) {
        String sql = "UPDATE pets SET nome = ?, data_nascimento = ?, raca = ?, sexo = ?, castrado = ?, vacinacao = ?, pronto_adocao = ? WHERE id = ? AND usuario_id = ?";
        
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, pet.getNome());
            ps.setString(2, pet.getDataNascimento().toString());
            ps.setString(3, pet.getRaca());
            ps.setString(4, pet.getSexo());
            ps.setBoolean(5, pet.isCastrado());
            ps.setString(6, pet.getVacinacao());
            ps.setBoolean(7, pet.isProntoAdocao());
            ps.setInt(8, pet.getId());
            ps.setInt(9, pet.getUsuarioId());
            
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Deletar pet
    public boolean deletar(int id, int usuarioId) {
        String sql = "DELETE FROM pets WHERE id = ? AND usuario_id = ?";
        
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, usuarioId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Listar pets do usuário
    public List<Pet> listarPorUsuario(int usuarioId) {
        List<Pet> pets = new ArrayList<>();
        String sql = "SELECT * FROM pets WHERE usuario_id = ? ORDER BY nome";
        
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Pet pet = new Pet();
                pet.setId(rs.getInt("id"));
                pet.setUsuarioId(rs.getInt("usuario_id"));
                pet.setNome(rs.getString("nome"));
                pet.setDataNascimento(LocalDate.parse(rs.getString("data_nascimento")));
                pet.setRaca(rs.getString("raca"));
                pet.setSexo(rs.getString("sexo"));
                pet.setCastrado(rs.getBoolean("castrado"));
                pet.setVacinacao(rs.getString("vacinacao"));
                pet.setProntoAdocao(rs.getBoolean("pronto_adocao"));
                
                pets.add(pet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return pets;
    }
}
