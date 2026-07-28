package repositories;

import models.ReservaQuarto;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class ReservaQuartoRepository {
    private ArrayList<ReservaQuarto> lista_reservas_quartos;


    public ReservaQuartoRepository() throws FileNotFoundException {
        this.lista_reservas_quartos = CsvReader.LerFicheiroCsvReservasQuartos("resources/reservas_quartos.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém as reservas dos quartos
     * @return Um array list com o conteúdo das reservas dos quartos
     */
    public ArrayList<ReservaQuarto> getLista_reservas_quartos() {
        return lista_reservas_quartos;
    }
}
