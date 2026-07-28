package models;

public class Cliente {
    private String id;
    private String nome;
    private String nacionalidade;
    private String email;
    private String telemovel;
    private String data_nascimento;
    private String consentimento_marketing;


    public Cliente(String id, String nome, String nacionalidade, String email, String telemovel, String data_nascimento, String consentimento_marketing) {
        this.id = id;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.email = email;
        this.telemovel = telemovel;
        this.data_nascimento = data_nascimento;
        this.consentimento_marketing = consentimento_marketing;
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

    public String getData_nascimento() {
        return data_nascimento;
    }

    public String getConsentimento_marketing() {
        return consentimento_marketing;
    }


    @Override
    public String toString() {
        return "ID: " + this.id + " | Nome: " + this.nome + " | Nacionalidade: " + this.nacionalidade + " | Email: " + this.email + " | Telemóvel: " + this.telemovel + "Data de Nascimento: " + this.data_nascimento + " | Consentimento de Marketing: " + this.consentimento_marketing;
    }
}
