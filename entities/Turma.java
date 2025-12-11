package entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Turma {

    private int id;
    private Curso curso;
    private Instrutor instrutor;
    private List<Aluno> alunos;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private int capacidadeMaxima;

    public Turma(int id,
                 Curso curso,
                 Instrutor instrutor,
                 LocalDate dataInicio,
                 LocalDate dataFim,
                 int capacidadeMaxima) {

        this.id = id;
        this.curso = curso;
        this.instrutor = instrutor;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.capacidadeMaxima = capacidadeMaxima;
        this.alunos = new ArrayList<>();
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public Curso getCurso() {
        return curso;
    }

    public Instrutor getInstrutor() {
        return instrutor;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public int getQuantidadeAlunos() {
        return alunos.size();
    }

    // SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public void setInstrutor(Instrutor instrutor) {
        this.instrutor = instrutor;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    // MÉTODOS DE NEGÓCIO

    // Tenta adicionar um aluno na turma respeitando a capacidade máxima
    public boolean adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            return false;
        }

        // verifica capacidade
        if (alunos.size() >= capacidadeMaxima) {
            return false; // turma cheia
        }

        // evita duplicado (mesmo id)
        for (Aluno a : alunos) {
            if (a.getId() == aluno.getId()) {
                return false; // já está na turma
            }
        }

        alunos.add(aluno);
        return true;
    }

    // Remove aluno pelo id e retorna se conseguiu ou não
    public boolean removerAlunoPorId(int idAluno) {
        for (Aluno a : alunos) {
            if (a.getId() == idAluno) {
                alunos.remove(a);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        String nomeCurso = (curso != null ? curso.getNome() : "Sem curso");
        String nomeInstrutor = (instrutor != null ? instrutor.getNome() : "Sem instrutor");

        return "TURMA {" +
                "ID: " + id +
                " | CURSO: " + nomeCurso +
                " | INSTRUTOR: " + nomeInstrutor +
                " | INÍCIO: " + dataInicio +
                " | FIM: " + dataFim +
                " | ALUNOS: " + alunos.size() + "/" + capacidadeMaxima +
                " }";
    }
}
