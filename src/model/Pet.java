package model;

import java.time.LocalDate;

public class Pet {
    private int id;
    private int usuarioId;
    private String nome;
    private LocalDate dataNascimento;
    private String raca;
    private String sexo;
    private boolean castrado;
    private String vacinacao;
    private boolean prontoAdocao;

    public Pet() {
    }

    public Pet(int id, int usuarioId, String nome, LocalDate dataNascimento, 
               String raca, String sexo, boolean castrado, String vacinacao, boolean prontoAdocao) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.raca = raca;
        this.sexo = sexo;
        this.castrado = castrado;
        this.vacinacao = vacinacao;
        this.prontoAdocao = prontoAdocao;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public boolean isCastrado() {
        return castrado;
    }

    public void setCastrado(boolean castrado) {
        this.castrado = castrado;
    }

    public String getVacinacao() {
        return vacinacao;
    }

    public void setVacinacao(String vacinacao) {
        this.vacinacao = vacinacao;
    }

    public boolean isProntoAdocao() {
        return prontoAdocao;
    }

    public void setProntoAdocao(boolean prontoAdocao) {
        this.prontoAdocao = prontoAdocao;
    }
}
