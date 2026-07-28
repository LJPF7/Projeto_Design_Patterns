package repositories;

import models.Quarto;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class QuartoRepository {
    private ArrayList<Quarto> lista_quartos;


    public QuartoRepository() throws FileNotFoundException {
        this.lista_quartos = CsvReader.LerFicheiroCsvQuartos("resources/quartos.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém os quartos
     * @return Um array list com o conteúdo dos quartos
     */
    public ArrayList<Quarto> getLista_quartos() {
        return lista_quartos;
    }
}
