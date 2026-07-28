package views;

import controllers.GuiaExperienciaController;
import models.VendaExperiencia;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static tools.Utils.*;

public class GuiaExperienciaView {
    private GuiaExperienciaController guia_experiencia;


    public GuiaExperienciaView() throws FileNotFoundException {
        this.guia_experiencia = new GuiaExperienciaController();
    }


    /**
     * Método que cria o menu do guia
     * @param username_guia É o identificador do gui que se autentica
     */
    public void menuGuia(String username_guia) {
        Scanner input = new Scanner(System.in);

        String opcao;
        boolean v = true;

        do {
            limparConsola();
            System.out.println("********** Menu do Guia **********");
            System.out.println("(1) Consultar Histórico de Experiências");
            System.out.println("(0) voltar ao Menu Anterior");

            System.out.print("\nEcolha uma opção: ");
            opcao = input.next();

            switch (opcao) {
                case "0": {
                    limparConsola();
                    v = false;
                }
                break;

                case "1": {
                    limparConsola();
                    System.out.println(">>> Histórico de Experiências <<<");
                    for (VendaExperiencia venda_atual : this.guia_experiencia.consultarHistoricoExperiencias(username_guia)) {
                        System.out.println(venda_atual);
                    }
                    System.out.println("+===================================+");
                    System.out.println("| Total de Adultos: " + this.guia_experiencia.totalAdultos(username_guia));
                    System.out.println("+===================================+");
                    System.out.println("| Total de Crianças: " + this.guia_experiencia.totalCriancas(username_guia));
                    System.out.println("+===================================+");
                    System.out.println("| Total Arrecadado: " + this.guia_experiencia.totalArrecadado(username_guia));
                    System.out.println("+===================================+");
                    System.out.println();
                    avancarEnter();
                    limparConsola();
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
