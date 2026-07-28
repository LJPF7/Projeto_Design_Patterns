package views;

import controllers.AdminController;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static tools.Utils.*;

public class AdminView {
    private AdminController admin_controller;


    public AdminView() throws FileNotFoundException {
        this.admin_controller = new AdminController();
    }


    /**
     * Método que cria o menu de administrador
     */
    public void menuAdmin() {
        Scanner input = new Scanner(System.in);

        String opcao;
        boolean v = true;
        do {
            limparConsola();
            System.out.println("************************ Menu do Administrador ************************");
            System.out.println("(1) Consultar Reservas/Receitas Mensais");
            System.out.println("(2) Consultar Tipologia de Quarto Mais Reservada");
            System.out.println("(3) Consultar Experiência Mais Procurada (Adultos) - Número de Bilhetes Vendidos");
            System.out.println("(4) Consultar Experiência Mais Procurada (Crianças) - Número de Bilhetes Vendidos");
            System.out.println("(5) Consultar Experiência Mais Lucrativa - Valor Total Arrecadado");
            System.out.println("(6) Consultar Experiência Menos Lucrativa - Valor Total Arrecadado");
            System.out.println("(7) Consultar Quarto com Melhor Preço/Semana");
            System.out.println("(8) Adicionar Novo Login");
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
                    funcionalidadeEmDesenvolvimento();                }
                break;

                case "2": {
                    limparConsola();
                    System.out.println(">>> Tipologia de Quarto Mais Reservada <<<");
                    System.out.println(this.admin_controller.consultarTipologiaQuartoMaisReservada());
                    System.out.println();
                    avancarEnter();
                    limparConsola();
                }
                break;

                case "3": {
                    funcionalidadeEmDesenvolvimento();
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

                case "6": {
                    funcionalidadeEmDesenvolvimento();
                }
                break;

                case "7": {
                    funcionalidadeEmDesenvolvimento();
                }
                break;

                case "8": {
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
