package views;

import controllers.ClienteController;
import jdk.management.jfr.FlightRecorderMXBean;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static tools.Utils.*;

public class ClienteView {
    private ClienteController cliente_controller;


    public ClienteView() throws FileNotFoundException {
        this.cliente_controller = new ClienteController();
    }


    /**
     * Método que cria o menu do cliente
     */
    public void menuCliente() {
        Scanner input = new Scanner(System.in);

        String opcao;
        boolean v = true;

        do {
            limparConsola();
            System.out.println("******** Menu do Cliente ********");
            System.out.println("(1) Consultar Quartos Disponíveis");
            System.out.println("(2) Consultar Experiências Disponíveis");
            System.out.println("(3) Consultar Experiência Favorita");
            System.out.println("(4) Consultar Experiência Top-Seller");
            System.out.println("(5) Avaliar uma Experiência");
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
                    System.out.println(">>> Experiência Favorita <<<");
                    System.out.println(this.cliente_controller.consultarExperienciaFavorita());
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
