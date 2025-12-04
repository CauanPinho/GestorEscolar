package entities;

import Enums.NivelCurso;

public class Curso {

    private int id;
    private String nome;
    private String descricao;
    private NivelCurso nivel;
    private Instrutor instrutor; // relação: um instrutor por curso

    public Curso(int id, String nome, String descricao, NivelCurso nivel, Instrutor instrutor) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.nivel = nivel;
        this.instrutor = instrutor;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public NivelCurso getNivel() {
        return nivel;
    }

    public Instrutor getInstrutor() {
        return instrutor;
    }

    // SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setNivel(NivelCurso nivel) {
        this.nivel = nivel;
    }

    public void setInstrutor(Instrutor instrutor) {
        this.instrutor = instrutor;
    }

    @Override
    public String toString() {
        return "CURSO {" +
                "ID: " + id +
                " | Nome: " + nome +
                " | Descrição: " + descricao +
                " | Nível: " + nivel +
                " | Instrutor: " + (instrutor != null ? instrutor.getNome() : "Não definido") +
                " }";
    }
}
