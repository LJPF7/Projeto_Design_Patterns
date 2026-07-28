package controllers;

import models.Quarto;
import models.ReservaQuarto;
import repositories.ReservaQuartoRepository;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class RececionistaController {
    private ReservaQuartoRepository reserva_quarto_repository;


    public RececionistaController() throws FileNotFoundException {
        this.reserva_quarto_repository = new ReservaQuartoRepository();
    }


    public void consultarQuartosDisponiveis() {

    }


    public void consultarQuartosReservados() {

    }


    /**
     * Método que consulta as reservas atuais
     * @return Um array list com todas as reservas atuais
     */
    public ArrayList<ReservaQuarto> consultarReservasAtuais() {
        ArrayList<ReservaQuarto> reservas_atuais = new ArrayList<ReservaQuarto>();

        for (ReservaQuarto reserva_quarto_atual : this.reserva_quarto_repository.getLista_reservas_quartos()) {
            reservas_atuais.add(reserva_quarto_atual);
        }
        return reservas_atuais;
    }


    public void efetuarUmaReserva() {

    }


    public void reservarUmaExperiencia() {

    }
}
