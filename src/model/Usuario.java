package model;

public class Usuario {
    private int id;
    private String nome;
    private String email;
    private String endereco;
    private int idade;

    public Usuario() {
        this.nome = nome;
        this.email = email;
        this.endereco = endereco;
        this.idade = idade;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getEndereco() {return endereco;}
    public void setEndereco(String endereco) {this.endereco = endereco;}
    public int getIdade() {return idade;}
    public void setIdade(int idade) {this.idade = idade;}


}
