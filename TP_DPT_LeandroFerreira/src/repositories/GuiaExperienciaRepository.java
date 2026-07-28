package repositories;

import models.GuiaExperiencia;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class GuiaExperienciaRepository {
    private ArrayList<GuiaExperiencia> lista_guias_experiencias;


    public GuiaExperienciaRepository() throws FileNotFoundException {
        this.lista_guias_experiencias = CsvReader.LerFicheiroCsvGuiasExperiencias("resources/guias_experiencias.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém as guias de experiências
     * @return Um array list com o conteúdo das guias de experiências
     */
    public ArrayList<GuiaExperiencia> getLista_guias_experiencias() {
        return lista_guias_experiencias;
    }
}
