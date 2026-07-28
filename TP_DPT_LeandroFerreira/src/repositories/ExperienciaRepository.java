package repositories;

import models.Experiencia;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class ExperienciaRepository {
    private ArrayList<Experiencia> lista_experiencias;


    public ExperienciaRepository() throws FileNotFoundException {
        this.lista_experiencias = CsvReader.LerFicheiroCsvExperiencias("resources/experiencias.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém as experiências
     * @return Um array list com o conteúdo das experiêcncias
     */
    public ArrayList<Experiencia> getLista_experiencias() {
        return lista_experiencias;
    }
}
