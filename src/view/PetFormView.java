package view;

import dao.PetDAO;
import model.Pet;
import model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PetFormView extends JDialog {
    
    private Pet pet;
    private Usuario usuario;
    private PetListView parent;
    private PetDAO petDAO;
    
    private JTextField nomeField;
    private JTextField dataNascimentoField;
    private JTextField racaField;
    private JComboBox<String> sexoBox;
    private JCheckBox castradoCheckBox;
    private JTextField vacinacaoField;
    private JCheckBox prontoAdocaoCheckBox;
    
    public PetFormView(PetListView parent, Pet pet, Usuario usuario) {
        super(parent, "Pet", true);
        
        this.pet = pet;
        this.usuario = usuario;
        this.parent = parent;
        this.petDAO = new PetDAO();
        
        setSize(450, 500);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        // Painel principal
        JPanel painel = new JPanel();
        painel.setBackground(new Color(220, 240, 200)); // Verde pastel
        painel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        JLabel titulo = new JLabel(pet == null ? "Novo Pet" : "Editar Pet");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setForeground(new Color(60, 120, 40));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painel.add(titulo, gbc);
        
        gbc.gridwidth = 1;
        
        // Nome
        adicionarCampo(painel, "Nome:", nomeField = new JTextField(20), gbc, 1);
        
        // Data de Nascimento (formato YYYY-MM-DD)
        adicionarCampo(painel, "Data Nascimento (YYYY-MM-DD):", dataNascimentoField = new JTextField(20), gbc, 2);
        
        // Raça
        adicionarCampo(painel, "Raça:", racaField = new JTextField(20), gbc, 3);
        
        // Sexo
        gbc.gridx = 0;
        gbc.gridy = 4;
        painel.add(new JLabel("Sexo:"), gbc);
        sexoBox = new JComboBox<>(new String[]{"Macho", "Fêmea"});
        sexoBox.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(sexoBox, gbc);
        
        // Castrado
        gbc.gridx = 0;
        gbc.gridy = 5;
        painel.add(new JLabel("Castrado:"), gbc);
        castradoCheckBox = new JCheckBox();
        castradoCheckBox.setBackground(new Color(220, 240, 200));
        gbc.gridx = 1;
        painel.add(castradoCheckBox, gbc);
        
        // Vacinação
        adicionarCampo(painel, "Vacinação (ex: Raiva, V8):", vacinacaoField = new JTextField(20), gbc, 6);
        
        // Pronto para Adoção
        gbc.gridx = 0;
        gbc.gridy = 7;
        painel.add(new JLabel("Pronto para Adoção:"), gbc);
        prontoAdocaoCheckBox = new JCheckBox();
        prontoAdocaoCheckBox.setBackground(new Color(220, 240, 200));
        gbc.gridx = 1;
        painel.add(prontoAdocaoCheckBox, gbc);
        
        // Definir cores dos campos
        nomeField.setBackground(new Color(255, 250, 200));
        dataNascimentoField.setBackground(new Color(255, 250, 200));
        racaField.setBackground(new Color(255, 250, 200));
        vacinacaoField.setBackground(new Color(255, 250, 200));
        
        // Preencher campos se for edição
        if (pet != null) {
            preencherCampos();
        }
        
        // Botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setBackground(new Color(220, 240, 200));
        
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(200, 230, 180));
        btnSalvar.setForeground(new Color(60, 120, 40));
        btnSalvar.addActionListener(e -> salvar());
        painelBotoes.add(btnSalvar);
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(220, 220, 220));
        btnCancelar.addActionListener(e -> dispose());
        painelBotoes.add(btnCancelar);
        
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);
        
        add(painel);
        setVisible(true);
    }
    
    private void adicionarCampo(JPanel painel, String label, JTextField field, GridBagConstraints gbc, int linha) {
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(new JLabel(label), gbc);
        field.setBackground(new Color(255, 250, 200)); // Amarelo pastel
        gbc.gridx = 1;
        painel.add(field, gbc);
    }
    
    private void preencherCampos() {
        nomeField.setText(pet.getNome());
        dataNascimentoField.setText(pet.getDataNascimento().toString());
        racaField.setText(pet.getRaca());
        sexoBox.setSelectedItem(pet.getSexo());
        castradoCheckBox.setSelected(pet.isCastrado());
        vacinacaoField.setText(pet.getVacinacao() != null ? pet.getVacinacao() : "");
        prontoAdocaoCheckBox.setSelected(pet.isProntoAdocao());
    }
    
    private void salvar() {
        if (nomeField.getText().isEmpty() || dataNascimentoField.getText().isEmpty() || 
            racaField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos obrigatórios!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            if (pet == null) {
                pet = new Pet();
                pet.setUsuarioId(usuario.getId());
            }
            
            pet.setNome(nomeField.getText());
            pet.setDataNascimento(LocalDate.parse(dataNascimentoField.getText()));
            pet.setRaca(racaField.getText());
            pet.setSexo((String) sexoBox.getSelectedItem());
            pet.setCastrado(castradoCheckBox.isSelected());
            pet.setVacinacao(vacinacaoField.getText());
            pet.setProntoAdocao(prontoAdocaoCheckBox.isSelected());
            
            boolean sucesso;
            if (pet.getId() == 0) {
                sucesso = petDAO.inserir(pet);
            } else {
                sucesso = petDAO.atualizar(pet);
            }
            
            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Pet salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                parent.atualizarLista();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar pet!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
//rmGCkZH9