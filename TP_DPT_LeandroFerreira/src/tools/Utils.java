package tools;

import java.util.Scanner;

public class Utils {

    /**
     * Procedimento que "limpa" a consola
     */
    public static void limparConsola() {
        // Importa o Scanner
        Scanner input = new Scanner(System.in);

        // Faz o for para "limpar" a consola
        for (int i = 0; i <= 70; i++) {
            System.out.println();
        }
    }


    /**
     * Procedimento que trava o programa e segue depois do utilizador carregar no Enter
     */
    public static void avancarEnter() {
        // Importa o Scanner
        Scanner input = new Scanner(System.in);

        System.out.print("Por favor prima <Enter> para continuar...");
        input.nextLine();
    }


    /**
     * Procedimento que exibe a menssagem das funcionalidades em desenvolvimento
     */
    public static void funcionalidadeEmDesenvolvimento() {
        limparConsola();
        System.out.println("Funcionalidade em desenvolvimento...\n");
        avancarEnter();
        limparConsola();
    }


    /**
     * Procedimento que exibe a menssagem quando o utilizador escolha uma opção inválida
     */
    public static void opcaoInvalida() {
        limparConsola();
        System.out.println("*** Opção inválida! ***\n");
        avancarEnter();
        limparConsola();
    }


    /**
     * Procedimento que exibe o CopyRight
     */
    public static void copyRight() {
        System.out.println("|@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@|");
        System.out.println("|@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@|");
        System.out.println("|@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@|");
        System.out.println("|@@@@@@@@@ Desenvolvido por: Leandro Ferreira @@@@@@@@@@|");
        System.out.println("|@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@|");
        System.out.println("|@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@|");
        System.out.println("|@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@|");

    }
}
