package entities;

public class Instrutor extends Pessoa{
    private String especialidade;
    private double valorHora;

    public Instrutor(int id;String nome,String email,String telefone,String especialidade,double valorHora){
        super(id,nome,email,telefone);
        this.especialidade=especialidade;
        this.valorHora=valorHora;
    }
    //getters
    public String getEspecialidade(){
        return especialidade;
    }
    public String getValorHora(){
        retrun valorHora;
    }
    //setters


    public void setEspecialidade(String especialidade){
        this.especialidade=especialidade;
    }
    public void setValorHora(douvle valorHora){
        this.valorHora=valorHora;
    }

    @Override
    public String toString(){
        return super.toString();
        "| ESPECIALIDADE : " + especialidade +
                "| VALOR HORA : " + valorHora;
    }

}