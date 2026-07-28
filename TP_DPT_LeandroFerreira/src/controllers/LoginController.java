package controllers;

import models.Login;
import repositories.LoginRepository;

import java.io.FileNotFoundException;

public class LoginController {
    private LoginRepository login_repository;


    public LoginController() throws FileNotFoundException {
        this.login_repository = new LoginRepository();
    }


    /**
     * Função que faz a validação de um utilizador
     * @param user_name_introduzido é o username do utilizador
     * @param password_introduzido é a palavra-passe do utilizador
     * @return Se a validação correu bem, retorna o tipo de utilizador, se a validação correu mal, retorna ums string de erro
     */
    public String validarLogin(String user_name_introduzido, String password_introduzido) {
        for (Login login_atual : this.login_repository.getLista_logins()) {
            if (login_atual.getUser_name().equals(user_name_introduzido) && login_atual.getPassword().equals(password_introduzido)) {
                return login_atual.getTipo_acesso();
            }
        }
        return "ERRO";
    }
}
