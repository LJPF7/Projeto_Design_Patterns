package views;

import controllers.RececionistaController;
import models.ReservaQuarto;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import static tools.Utils.*;

public class RececionistaView {
    private RececionistaController rececionista_controller;


    public RececionistaView() throws FileNotFoundException {
        this.rececionista_controller = new RececionistaController();
    }


    /**
     * Método que cria o menu do rececionista
     */
    public void menuRececionista() {
        Scanner input = new Scanner(System.in);

        String opcao;
        boolean v = true;

        do {
            limparConsola();
            System.out.println("****** Menu do Rececionista ******");
            System.out.println("(1) Consultar Quartos Disponíveis");
            System.out.println("(2) Consultar Quartos Reservados");
            System.out.println("(3) Consultar Reservas Atuais");
            System.out.println("(4) Efetuar Uma Reserva");
            System.out.println("(5) Reservar Uma Experiência");
            System.out.println("(0) Voltar ao Menu Anterior");

            System.out.print("\nEscolha uma opção: ");
            opcao = input.next();

            switch (opcao) {
                case "0": {
                    limparConsola();
                    v = false;
                }
                break;

                case "1": {
                    funcionalidadeEmDesenvolvimento();
                }
                break;

                case "2": {
                    funcionalidadeEmDesenvolvimento();
                }
                break;

                case "3": {
                    limparConsola();

                    ArrayList<ReservaQuarto> reservas_atuais = this.rececionista_controller.consultarReservasAtuais();

                    System.out.println(">>> Reservas Atuais <<<");

                    for (ReservaQuarto reserva_atual : reservas_atuais) {
                        System.out.println(reserva_atual);
                    }

                    System.out.println();
                    avancarEnter();
                    limparConsola();
                }
                break;

                case "4": {
                    funcionalidadeEmDesenvolvimento();
                }
                break;

                case "5": {
                    funcionalidadeEmDesenvolvimento();
                }
                break;

                default: {
                    opcaoInvalida();
                }
                break;
            }
        } while (v);
    }
}
