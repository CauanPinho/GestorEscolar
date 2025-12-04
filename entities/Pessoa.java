package entities;

public abstract class Pessoa {

    private int id;
    private String nome;
    private String email;
    private String telefone;

    public Pessoa(int id, String nome, String email, String telefone) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    // SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    // toString sobrescrito
    @Override
    public String toString() {
        return "ID: " + id +
                " | NOME: " + nome +
                " | EMAIL: " + email +
                " | TELEFONE: " + telefone;
    }
}
