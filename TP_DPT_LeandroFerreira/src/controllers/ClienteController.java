package controllers;

import models.Experiencia;
import models.Quarto;
import models.RatingExperiencia;
import models.ReservaQuarto;
import repositories.ExperienciaRepository;
import repositories.QuartoRepository;
import repositories.RatingExperienciaRepository;
import repositories.ReservaQuartoRepository;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class ClienteController {
    private ExperienciaRepository experiencia_repository;
    private RatingExperienciaRepository rating_experiencia_repository;


    public ClienteController() throws FileNotFoundException {
        this.experiencia_repository = new ExperienciaRepository();
        this.rating_experiencia_repository = new RatingExperienciaRepository();
    }


    public void consultarQuartosDisponiveis() {

    }


    public void consultarExperienciasDisponiveis() {

    }


    /**
     * Método que consulta a experiência favorita, isto é, com o melhor rating
     * @return Um objeto da classe Experiencia
     */
    public Experiencia consultarExperienciaFavorita() {
        int rating_melhor_experiencia = 0;
        String id_melhor_experiencia = "";
        Experiencia experiencia_favorita = null;

        for (RatingExperiencia rating_experiencia_atual : this.rating_experiencia_repository.getLista_ratings_experiencias()) {
            if (rating_experiencia_atual.getRating_experiencia() > rating_melhor_experiencia) {
                rating_melhor_experiencia = rating_experiencia_atual.getRating_experiencia();
                id_melhor_experiencia = rating_experiencia_atual.getId_experiencia();
            }
        }

        for (Experiencia melhor_experiencia_atual : this.experiencia_repository.getLista_experiencias()) {
            if (melhor_experiencia_atual.getId().equals(id_melhor_experiencia)) {
                experiencia_favorita = melhor_experiencia_atual;
            }
        }
        return experiencia_favorita;
    }


    public void consultarExperienciaTopSeller() {

    }


    public void avaliarUmaExperiencia() {

    }
}
