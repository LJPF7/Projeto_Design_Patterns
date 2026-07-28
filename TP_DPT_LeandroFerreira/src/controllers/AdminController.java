package controllers;

import models.Quarto;
import models.ReservaQuarto;
import models.Tipologia;
import repositories.QuartoRepository;
import repositories.ReservaQuartoRepository;
import repositories.TipologiaRepository;

import java.io.FileNotFoundException;

public class AdminController {
    private ReservaQuartoRepository reserva_quarto_repository;
    private QuartoRepository quarto_repository;
    private TipologiaRepository tipologia_repository;


    public AdminController() throws FileNotFoundException {
        this.reserva_quarto_repository = new ReservaQuartoRepository();
        this.quarto_repository = new QuartoRepository();
        this.tipologia_repository = new TipologiaRepository();
    }


    public void consultarReservasMensais() {

    }

    /**
     * Método que consulta a tipologia mais reservada
     * @return Um objeto da classe Tipologia
     */
    public Tipologia consultarTipologiaQuartoMaisReservada() {
        Quarto quarto_mais_reservado = null;
        int contador = 0, quantidade_maior_reserva = 0, linha = 0;

        //
        for (Quarto quarto_atual : this.quarto_repository.getLista_quartos()) {
            for (ReservaQuarto reserva_atual : this.reserva_quarto_repository.getLista_reservas_quartos()) {
                if (reserva_atual.getNumero_quarto().equals(quarto_atual.getNumero_quarto())) {
                    contador++;
                }
            }
            if (contador > quantidade_maior_reserva) {
                quantidade_maior_reserva = contador;
                quarto_mais_reservado = quarto_atual;
            }
            contador = 0;
        }

        Tipologia tipologia_mais_reservada = null;
        for (Tipologia tipologia_atual : this.tipologia_repository.getLista_tipologia()) {
            if (tipologia_atual.getId().equals(quarto_mais_reservado.getId_tipologia())) {
                tipologia_mais_reservada = tipologia_atual;
            }
        }
        return tipologia_mais_reservada;
    }


    public void consultarExperienciaMaisProcuradaAdultos() {

    }


    public void consultarExperienciaMaisPorcuradaCriancas() {

    }


    public void consultarExperienciaMaisLucrativa() {

    }


    public void consultarExperienciaMenosLucrativa() {

    }


    public void consultarQuartoMelhorPrecoSemana() {

    }


    public void adicionarNovoLogin() {

    }
}
