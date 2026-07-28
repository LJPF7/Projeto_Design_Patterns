package models;

public class RatingExperiencia {
    private String id;
    private String id_experiencia;
    private int rating_experiencia;
    private int rating_guia;


    public RatingExperiencia(String id, String id_experiencia, int rating_experiencia, int rating_guia) {
        this.id = id;
        this.id_experiencia = id_experiencia;
        this.rating_experiencia = rating_experiencia;
        this.rating_guia = rating_guia;
    }


    public String getId() {
        return id;
    }

    public String getId_experiencia() {
        return id_experiencia;
    }

    public int getRating_experiencia() {
        return rating_experiencia;
    }

    public int getRating_guia() {
        return rating_guia;
    }


    public String toString() {
        return "ID: " + this.id + " | ID da Experiência: " + this.id_experiencia + " | Rating Experiência: " + this.rating_experiencia + " | Rating Guia: " + this.rating_guia;
    }
}
