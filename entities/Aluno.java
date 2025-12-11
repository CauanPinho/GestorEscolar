package entities;

import java.time.LocalDate;

public class Aluno extends Pessoa {

    private LocalDate dataCadastro;

    public Aluno(int id, String nome, String email, String telefone, LocalDate dataCadastro) {
        super(id, nome, email, telefone);
        this.dataCadastro = dataCadastro;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | DATA DE CADASTRO: " + dataCadastro;
    }
}
