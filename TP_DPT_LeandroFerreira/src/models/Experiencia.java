package models;

public class Experiencia {
    private String id;
    private String nome;
    private String id_guia_experiencia;
    private double preco_adulto;
    private double preco_crianca;


    public Experiencia(String id, String nome, String id_guia_experiencia, double preco_adulto, double preco_crianca) {
        this.id = id;
        this. nome = nome;
        this.id_guia_experiencia = id_guia_experiencia;
        this.preco_adulto = preco_adulto;
        this.preco_crianca = preco_crianca;
    }


    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getId_guia_experiencia() {
        return id_guia_experiencia;
    }

    public double getPreco_adulto() {
        return preco_adulto;
    }

    public double getPreco_crianca() {
        return preco_crianca;
    }


    @Override
    public String toString() {
        return "ID: " + this.id + " | Nome: " + this.nome + " | ID do Guia de Experiência: " + this.id_guia_experiencia + " | Preço Adulto: " + this.preco_adulto + " | Preço Criança: " + this.preco_crianca;
    }
}
