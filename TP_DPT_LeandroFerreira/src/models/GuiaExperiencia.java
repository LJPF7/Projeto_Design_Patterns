package models;

public class GuiaExperiencia {
    private String id;
    private String nome;
    private String nacionalidade;
    private String email;
    private String telemovel;


    public GuiaExperiencia(String id, String nome, String nacionalidade, String email, String telemovel) {
        this.id = id;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.email = email;
        this.telemovel = telemovel;
    }


    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public String getEmail() {
        return email;
    }

    public String getTelemovel() {
        return telemovel;
    }


    @Override
    public String toString() {
        return "ID: " + this.id + " | Nome: " + this.nome + " | Nacionalidade: " + this.nacionalidade + " | Email: " + this.email + " | Telemóvel: " + this.telemovel;
    }
}
