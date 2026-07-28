package models;

public class Quarto {
    private String numero_quarto;
    private String id_tipologia;


    public Quarto(String numero_quarto, String id_tipologia) {
        this.numero_quarto = numero_quarto;
        this.id_tipologia = id_tipologia;
    }


    public String getNumero_quarto() {
        return numero_quarto;
    }

    public String getId_tipologia() { return id_tipologia; }


    @Override
    public String toString() {
        return "Número do Quarto: " + this.numero_quarto + "ID da Tipologia: " + this.id_tipologia;
    }
}
