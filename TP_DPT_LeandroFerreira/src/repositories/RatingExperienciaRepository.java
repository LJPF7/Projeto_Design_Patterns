package repositories;

import models.RatingExperiencia;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class RatingExperienciaRepository {
    private ArrayList<RatingExperiencia> lista_ratings_experiencias;


    public RatingExperienciaRepository() throws FileNotFoundException {
        this.lista_ratings_experiencias = CsvReader.LerFicheiroCsvRatingsExperiencias("resources/ratings_experiencias.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém os ratinhs de experiências
     * @return Um array list com o conteúdo dos ratings de experiências
     */
    public ArrayList<RatingExperiencia> getLista_ratings_experiencias() {
        return lista_ratings_experiencias;
    }
}
