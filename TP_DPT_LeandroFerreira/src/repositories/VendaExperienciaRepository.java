package repositories;

import models.VendaExperiencia;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class VendaExperienciaRepository {
    private ArrayList<VendaExperiencia> lista_vendas_experiencias;


    public VendaExperienciaRepository() throws FileNotFoundException {
        this.lista_vendas_experiencias = CsvReader.LerFicheiroCsvVendaExperiencia("resources/vendas_experiencias.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém as vendas de experiências
     * @return Um array list com o conteúdo das vendas de experiências
     */
    public ArrayList<VendaExperiencia> getLista_vendas_experiencias() {
        return lista_vendas_experiencias;
    }
}
