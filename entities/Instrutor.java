package entities;

public class Instrutor extends Pessoa {

    private String especialidade;
    private double valorHora;

    public Instrutor(int id, String nome, String email, String telefone,
                     String especialidade, double valorHora) {
        super(id, nome, email, telefone);
        this.especialidade = especialidade;
        this.valorHora = valorHora;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | ESPECIALIDADE: " + especialidade +
                " | VALOR/HORA: " + valorHora;
    }
}
