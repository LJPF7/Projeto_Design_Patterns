package views;

import controllers.LoginController;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static java.lang.Thread.sleep;
import static tools.Utils.*;

public class LoginView {
    private LoginController login_controller;


    public LoginView() throws FileNotFoundException {
        this.login_controller = new LoginController();
    }

    /**
     * Método que cria o menu do login
     * @throws FileNotFoundException
     * @throws InterruptedException
     */
    public void menuLogin() throws FileNotFoundException, InterruptedException {
        Scanner input = new Scanner(System.in);

        String opcao;
        boolean v = true;

        do {
            System.out.println("\n*** Menu Principal ***");
            System.out.println("1. Cliente");
            System.out.println("2. Staff");
            System.out.println("0. Encerrar");

            System.out.print("\nEscolha uma opção: ");
            opcao = input.next();
             switch (opcao) {
                 case "0": {
                    limparConsola();
                     System.out.println("A sair...\n");
                     v = false;
                     copyRight();
                 }
                 break;

                 case "1": {
                     limparConsola();
                     ClienteView cliente_view = new ClienteView();
                     cliente_view.menuCliente();

                 }
                 break;

                 case "2": {
                     limparConsola();
                     this.staffLogin();
                 }
                 break;

                 default: {
                     opcaoInvalida();
                 }
                 break;
             }
        } while (v);
    }


    /**
     * Método que cria o login do staff
     * @throws InterruptedException
     * @throws FileNotFoundException
     */
    public void staffLogin() throws InterruptedException, FileNotFoundException {
        Scanner input = new Scanner(System.in);

        limparConsola();

        String username, password;

        System.out.print("Nome de Utilizador: ");
        username = input.next();

        System.out.print("Palavra-passe: ");
        password = input.next();

        switch (login_controller.validarLogin(username, password)) {
            case "ADMIN": {
                limparConsola();
                System.out.println("*** Autenticação de ADMINISTRADOR realizada com sucesso! ***\n");
                avancarEnter();
                limparConsola();
                AdminView admin_view = new AdminView();
                admin_view.menuAdmin();
            }
            break;

            case "GESTAO": {
                limparConsola();
                System.out.println("*** Autenticação de GESTOR realizada com sucesso! ***\n");
                avancarEnter();
                limparConsola();
                RececionistaView rececionista_view = new RececionistaView();
                rececionista_view.menuRececionista();
            }
            break;

            case "GUIA": {
                limparConsola();
                System.out.println("*** Autenticação de GUIA realizada com sucesso! ***\n");
                avancarEnter();
                limparConsola();
                GuiaExperienciaView guia_view = new GuiaExperienciaView();
                guia_view.menuGuia(username);
            }
            break;

            case "ERRO": {
                System.out.println("\n*** Credenciais inválidas! ***\n");
                avancarEnter();
                limparConsola();
            }
            break;
        }

    }
}
