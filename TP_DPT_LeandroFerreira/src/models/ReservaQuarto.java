package models;

public class ReservaQuarto {
    private String id;
    private String numero_quarto;
    private String id_cliente;
    private int ano;
    private int mes;
    private int semana;


    public ReservaQuarto(String id, String numero_quarto, String id_cliente, int ano, int mes, int semana) {
        this.id = id;
        this.numero_quarto = numero_quarto;
        this.id_cliente = id_cliente;
        this.ano = ano;
        this.mes = mes;
        this.semana = semana;
    }


    public String getId() {
        return id;
    }

    public String getNumero_quarto() {
        return numero_quarto;
    }

    public String getId_cliente() {
        return id_cliente;
    }

    public int getAno() {
        return ano;
    }

    public int getMes() {
        return mes;
    }

    public int getSemana() {
        return semana;
    }


    public String toString() {
        return "ID: " + this.id + " | Número do Quarto: " + this.numero_quarto + " | ID do Cliente: " + this.id_cliente + " | Ano: " + this.ano + " | Mês: " + this.mes + " | Semana: " + this.semana;
    }
}
