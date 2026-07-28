package repositories;

import models.Cliente;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class ClienteRepository {
    private ArrayList<Cliente> lista_clientes;


    public ClienteRepository() throws FileNotFoundException {
        this.lista_clientes = CsvReader.LerFicheiroCsvClientes("resources/clientes.csv");
    }


    /**
     * Método de acesso, permissão do tipo get que permite a visualização do conteúdo da array list que contém os clientes
     * @return Um array list com o conteúdo dos clientes
     */
    public ArrayList<Cliente> getLista_clientes() {
        return lista_clientes;
    }
}
