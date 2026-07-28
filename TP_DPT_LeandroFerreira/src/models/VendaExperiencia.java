package models;

public class VendaExperiencia {
    private String id;
    private String id_experiencia;
    private String tipo_cliente;
    private int ano;
    private int mes;


    public VendaExperiencia(String id, String id_experiencia, String tipo_cliente, int ano, int mes) {
        this.id = id;
        this.id_experiencia = id_experiencia;
        this.tipo_cliente = tipo_cliente;
        this.ano = ano;
        this.mes = mes;
    }


    public String getId() {
        return id;
    }

    public String getId_experiencia() {
        return id_experiencia;
    }

    public String getTipo_cliente() {
        return tipo_cliente;
    }

    public int getAno() {
        return ano;
    }

    public int getMes() {
        return mes;
    }


    public String toString() {
        return "ID: " + this.id + " | ID da Experiência: " + this.id_experiencia + " | Tipo de Cliente: " + this.tipo_cliente + " | Ano: " + this.ano + " | Mês: " + this.mes;
    }
}
