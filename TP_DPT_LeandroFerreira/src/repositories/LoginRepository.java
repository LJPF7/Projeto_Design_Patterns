package repositories;

import models.Login;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class LoginRepository {
    private ArrayList<Login> lista_logins;


    public LoginRepository() throws FileNotFoundException {
        this.lista_logins = CsvReader.LerFicheiroCsvLogins("resources/logins.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém os logins
     * @return Um array list com o conteúdo dos logins
     */
    public ArrayList<Login> getLista_logins() {
        return lista_logins;
    }
}
