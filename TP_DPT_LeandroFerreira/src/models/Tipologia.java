package models;

public class Tipologia {
    private String id;
    private String descricao;
    private double preco_por_semana;


    public Tipologia(String id, String descricao, double preco_por_semana) {
        this.id = id;
        this.descricao = descricao;
        this.preco_por_semana = preco_por_semana;
    }


    public String getId() { return id; }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco_por_semana() {
        return preco_por_semana;
    }


    public String toString() {
        return "ID: " + this.id + " | Descrição: " + this.descricao + " | Preço por Semana: " + this.preco_por_semana;
    }
}
