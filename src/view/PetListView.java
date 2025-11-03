package view;

import dao.PetDAO;
import model.Pet;
import model.Usuario;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.List;

public class PetListView extends JFrame {
    
    private Usuario usuarioLogado;
    private PetDAO petDAO;
    private PetTableModel tableModel;
    private JTable tabela;
    
    public PetListView(Usuario usuario) {
        this.usuarioLogado = usuario;
        this.petDAO = new PetDAO();
        
        setTitle("Meus Pets - " + usuario.getNome());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 550);
        setLocationRelativeTo(null);
        
        // Painel principal com cor pastel
        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(new Color(220, 240, 200)); // Verde pastel
        
        // Painel de título com botão de alterar senha
        JPanel painelTitulo = new JPanel(new BorderLayout());
        painelTitulo.setBackground(new Color(200, 230, 180));
        painelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titulo = new JLabel("Meus Pets");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(60, 120, 40));
        painelTitulo.add(titulo, BorderLayout.WEST);
        
        // Painel com botão de alterar senha
        JPanel painelSettings = new JPanel();
        painelSettings.setBackground(new Color(200, 230, 180));
        
        JButton btnAlterarSenha = new JButton("🔑 Alterar Senha");
        btnAlterarSenha.setBackground(new Color(255, 240, 160)); // Amarelo pastel
        btnAlterarSenha.setForeground(new Color(200, 150, 0));
        btnAlterarSenha.setFont(new Font("Arial", Font.BOLD, 11));
        btnAlterarSenha.addActionListener(e -> abrirAlterarSenha());
        painelSettings.add(btnAlterarSenha);
        
        painelTitulo.add(painelSettings, BorderLayout.EAST);
        painelPrincipal.add(painelTitulo, BorderLayout.NORTH);
        
        // Tabela de pets
        tableModel = new PetTableModel();
        tabela = new JTable(tableModel);
        tabela.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        tabela.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBackground(new Color(220, 240, 200));
        painelPrincipal.add(scrollPane, BorderLayout.CENTER);
        
        // Painel de botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setBackground(new Color(220, 240, 200));
        painelBotoes.setLayout(new FlowLayout());
        
        JButton btnNovo = new JButton("Novo Pet");
        btnNovo.setBackground(new Color(200, 230, 180));
        btnNovo.setForeground(new Color(60, 120, 40));
        btnNovo.addActionListener(e -> abrirFormulario(null));
        painelBotoes.add(btnNovo);
        
        JButton btnEditar = new JButton("Editar");
        btnEditar.setBackground(new Color(255, 240, 160));
        btnEditar.setForeground(new Color(200, 150, 0));
        btnEditar.addActionListener(e -> editarPet());
        painelBotoes.add(btnEditar);
        
        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setBackground(new Color(255, 200, 200));
        btnExcluir.setForeground(new Color(180, 0, 0));
        btnExcluir.addActionListener(e -> excluirPet());
        painelBotoes.add(btnExcluir);
        
        JButton btnSair = new JButton("Sair");
        btnSair.setBackground(new Color(220, 220, 220));
        btnSair.addActionListener(e -> sair());
        painelBotoes.add(btnSair);
        
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        
        add(painelPrincipal);
        
        // Carregar pets
        carregarPets();
        
        setVisible(true);
    }
    
    private void carregarPets() {
        List<Pet> pets = petDAO.listarPorUsuario(usuarioLogado.getId());
        tableModel.setPets(pets);
    }
    
    private void abrirFormulario(Pet pet) {
        new PetFormView(this, pet, usuarioLogado);
    }
    
    private void editarPet() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada >= 0) {
            Pet pet = tableModel.getPetAt(linhaSelecionada);
            abrirFormulario(pet);
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um pet para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void excluirPet() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada >= 0) {
            Pet pet = tableModel.getPetAt(linhaSelecionada);
            int confirmacao = JOptionPane.showConfirmDialog(this, 
                    "Deseja excluir " + pet.getNome() + "?", 
                    "Confirmação", 
                    JOptionPane.YES_NO_OPTION);
            
            if (confirmacao == JOptionPane.YES_OPTION) {
                if (petDAO.deletar(pet.getId(), usuarioLogado.getId())) {
                    JOptionPane.showMessageDialog(this, "Pet excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    carregarPets();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um pet para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void abrirAlterarSenha() {
        new AlterarSenhaView(this, usuarioLogado);
    }
    
    private void sair() {
        dispose();
        new LoginView();
    }
    
    public void atualizarLista() {
        carregarPets();
    }
    
    // Modelo de tabela
    class PetTableModel extends AbstractTableModel {
        private String[] colunas = {"Nome", "Raça", "Sexo", "Castrado", "Vacinação", "Pronto p/ Adoção"};
        private List<Pet> pets;
        
        public void setPets(List<Pet> pets) {
            this.pets = pets;
            fireTableDataChanged();
        }
        
        public Pet getPetAt(int row) {
            return pets.get(row);
        }
        
        @Override
        public int getRowCount() {
            return pets == null ? 0 : pets.size();
        }
        
        @Override
        public int getColumnCount() {
            return colunas.length;
        }
        
        @Override
        public String getColumnName(int col) {
            return colunas[col];
        }
        
        @Override
        public Object getValueAt(int row, int col) {
            Pet pet = pets.get(row);
            switch (col) {
                case 0: return pet.getNome();
                case 1: return pet.getRaca();
                case 2: return pet.getSexo();
                case 3: return pet.isCastrado() ? "Sim" : "Não";
                case 4: return pet.getVacinacao();
                case 5: return pet.isProntoAdocao() ? "Sim" : "Não";
                default: return null;
            }
        }
        
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    }
}