package entities;

import java.time.LocalDate;
import Enums.StatusMatricula;

public class Matricula {

    private int id;
    private Aluno aluno;
    private Curso curso;
    private Turma turma;
    private LocalDate dataMatricula;
    private double valor;
    private StatusMatricula status;

    public Matricula(int id,
                     Aluno aluno,
                     Curso curso,
                     Turma turma,
                     LocalDate dataMatricula,
                     double valor,
                     StatusMatricula status) {

        this.id = id;
        this.aluno = aluno;
        this.curso = curso;
        this.turma = turma;
        this.dataMatricula = dataMatricula;
        this.valor = valor;
        this.status = status;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Curso getCurso() {
        return curso;
    }

    public Turma getTurma() {
        return turma;
    }

    public LocalDate getDataMatricula() {
        return dataMatricula;
    }

    public double getValor() {
        return valor;
    }

    public StatusMatricula getStatus() {
        return status;
    }

    // SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public void setDataMatricula(LocalDate dataMatricula) {
        this.dataMatricula = dataMatricula;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setStatus(StatusMatricula status) {
        this.status = status;
    }


    public void ativar() {
        this.status = StatusMatricula.ATIVA;
    }

    public void cancelar() {
        this.status = StatusMatricula.CANCELADA;
    }

    public void concluir() {
        this.status = StatusMatricula.CONCLUIDA;
    }


    @Override
    public String toString() {
        return "ID: " + id +
                " | ALUNO: " + aluno.getNome() +
                " | CURSO: " + curso.getNome() +
                " | TURMA: " + turma.getId() +
                " | DATA MATRÍCULA: " + dataMatricula +
                " | VALOR: " + valor +
                " | STATUS: " + status;
    }
}
