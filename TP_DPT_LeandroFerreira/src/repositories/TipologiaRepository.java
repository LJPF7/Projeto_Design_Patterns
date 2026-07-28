package repositories;

import models.Tipologia;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class TipologiaRepository {
    private ArrayList<Tipologia> lista_tipologia;


    public TipologiaRepository() throws FileNotFoundException {
        this.lista_tipologia = CsvReader.LerFicheiroCsvTipologia("resources/tipologia.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém as tipologias
     * @return Um array list com o conteúdo das tipologias
     */
    public ArrayList<Tipologia> getLista_tipologia() {
        return lista_tipologia;
    }
}
