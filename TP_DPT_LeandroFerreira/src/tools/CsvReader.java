package tools;

import models.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class CsvReader {

    /**
     * Método que faz a leitura do ficheiro clientes.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro clientes.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<Cliente> LerFicheiroCsvClientes(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheiro = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheiro);

        // Inicializa a lista de clientes que será retornada pela função
        ArrayList<Cliente> lista_clientes = new ArrayList<Cliente>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(";");

            // Declara as variáveis que são os parâmetros para o objeto cliente_atual da classe Cliente
            String id = linha_separada[0];
            String nome = linha_separada[1];
            String nacionalidade = linha_separada[2];
            String email = linha_separada[3];
            String telemovel = linha_separada[4];
            String data_nascimento = linha_separada[5];
            String consentimento_marketing = linha_separada[6];

            // Cria o novo objeto cliente_atual da classe Cliente
            Cliente cliente_atual = new Cliente(id, nome, nacionalidade, email, telemovel, data_nascimento, consentimento_marketing);

            // Adiciona o cliente_atual no array lista_clientes
            lista_clientes.add(cliente_atual);
        }
        return lista_clientes;
    }


    /**
     * Método que faz a leitura do ficheiro experiencias.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro experiencias.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<Experiencia> LerFicheiroCsvExperiencias(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheiro = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheiro);

        // Inicializa a lista de experiências que será retornada pela função
        ArrayList<Experiencia> lista_experiencias = new ArrayList<Experiencia>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(",");

            // Declara as variáveis que são os parâmetros para o objeto experiencia_atual da classe Experiencia
            String id = linha_separada[0];
            String nome = linha_separada[1];
            String id_guia_experiencia = linha_separada[2];
            double preco_adulto = Double.parseDouble(linha_separada[3]);
            double preco_crianca = Double.parseDouble(linha_separada[4]);

            // Cria o objeto experiencia_atual da classe Experiencia
            Experiencia experiencia_atual = new Experiencia(id, nome, id_guia_experiencia, preco_adulto, preco_crianca);

            // Adiciona a experiencia_atual ao array lista_experiencias
            lista_experiencias.add(experiencia_atual);
        }
        return lista_experiencias;
    }


    /**
     * Método que faz a leitura do ficheiro guias_experiencias.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro guias_experiencias.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<GuiaExperiencia> LerFicheiroCsvGuiasExperiencias(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheiro = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheiro);

        // Inicializa a lista de guias de experiências que será retornada pela função
        ArrayList<GuiaExperiencia> lista_guias_experiencias = new ArrayList<GuiaExperiencia>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(";");

            // Declara as variáveis que são os parâmetros para o objeto guia_experiencia_atual da classe GuiaExperiencia
            String id = linha_separada[0];
            String nome = linha_separada[1];
            String nacionalidade = linha_separada[2];
            String email = linha_separada[3];
            String telemovel = linha_separada[4];

            // Cria o objeto experiencia_atual da classe GuiaExperiencia
            GuiaExperiencia guia_experiencia_atual = new GuiaExperiencia(id, nome, nacionalidade, email, telemovel);

            // Adiciona a experiencia_atual no array lista_guias_experiencias
            lista_guias_experiencias.add(guia_experiencia_atual);
        }
        return lista_guias_experiencias;
    }


    /**
     * Método que faz a leitura do ficheiro logins.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro logins.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<Login> LerFicheiroCsvLogins(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheio = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheio);

        // Inicializa a lista de logins que será retornada pela função
        ArrayList<Login> lista_logins = new ArrayList<Login>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(",");

            // Declara as variáveis que são os parâmetros para o objeto login_atual da classe Login
            String user_name = linha_separada[0];
            String password = linha_separada[1];
            String tipo_acesso = linha_separada[2];

            // Cria o objeto login_atual da classe Login
            Login login_atual = new Login(user_name, password, tipo_acesso);

            // Adiciona o login_atual no array lista_logins
            lista_logins.add(login_atual);
        }
        return lista_logins;
    }


    /**
     * Método que faz a leitura do ficheiro quartos.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro quartos.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<Quarto> LerFicheiroCsvQuartos(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheiro = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheiro);

        // Inicializa a lista de quartos que será retornada pela função
        ArrayList<Quarto> lista_quartos = new ArrayList<Quarto>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(",");

            // Declara as variáveis que são os parâmetros para o objeto quarto_atual da classe Quarto
            String numero_quarto = linha_separada[0];
            String id_tipologia = linha_separada[1];

            // Cria o objeto quarto_atual da classe Quarto
            Quarto quarto_atual = new Quarto(numero_quarto, id_tipologia);

            // Adiciona o login_atual no array lista_logins
            lista_quartos.add(quarto_atual);
        }
        return lista_quartos;
    }


    /**
     * Método que faz a leitura do ficheiro ratings_experiencias.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro ratings_experiencias.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<RatingExperiencia> LerFicheiroCsvRatingsExperiencias(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheiro = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheiro);

        // Inicializa a lista de ratings de experiências que será retornada pela função
        ArrayList<RatingExperiencia> lista_guias_experiencias = new ArrayList<RatingExperiencia>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(",");

            // Declara as variáveis que são os parâmetros para o objeto rating_experiencia_atual da classe RatingExperiencia
            String id = linha_separada[0];
            String id_experiencia = linha_separada[1];
            int rating_experiencia = Integer.parseInt(linha_separada[2]);
            int rating_guia = Integer.parseInt(linha_separada[3]);

            // Cria o objeto quarto_atual da classe RatingExperiencia
            RatingExperiencia rating_experiencia_atual = new RatingExperiencia(id, id_experiencia, rating_experiencia, rating_guia);

            // Adiciona o rating_experiencia_atual no array lista_guias_experiencias
            lista_guias_experiencias.add(rating_experiencia_atual);
        }
        return lista_guias_experiencias;
    }


    /**
     * Método que faz a leitura do ficheiro reservas_quartos.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro reservas_quartos.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<ReservaQuarto> LerFicheiroCsvReservasQuartos(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheiro = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheiro);

        // Inicializa a lista de reservas de quartos que será retornada pela função
        ArrayList<ReservaQuarto> lista_reservas_quartos = new ArrayList<ReservaQuarto>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(",");

            // Declara as variáveis que são os parâmetros para o objeto reserva_quarto_atual da classe ReservaQuarto
            String id = linha_separada[0];
            String num_quarto = linha_separada[1];
            String id_cliente = linha_separada[2];
            int ano = Integer.parseInt(linha_separada[3]);
            int mes = Integer.parseInt(linha_separada[4]);
            int semana = Integer.parseInt(linha_separada[5]);

            // Cria o objeto reserva_quarto_atual da classe ReservaQuarto
            ReservaQuarto reserva_quarto_atual  = new ReservaQuarto(id, num_quarto, id_cliente, ano, mes, semana);

            // Adiciona o reserva_quarto_atual no array lista_reservas_quartos
            lista_reservas_quartos.add(reserva_quarto_atual);
        }
        return lista_reservas_quartos;
    }


    /**
     * Método que faz a leitura do ficheiro tipologias.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro tipologias.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<Tipologia> LerFicheiroCsvTipologia(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheiro = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheiro);

        // Inicializa a lista de tipologias que será retornada pela função
        ArrayList<Tipologia> lista_tipologia = new ArrayList<Tipologia>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(",");

            // Declara as variáveis que são os parâmetros para o objeto tipologia_atual da classe Tipologia
            String id = linha_separada[0];
            String descricao = linha_separada[1];
            double preco_por_semana = Double.parseDouble(linha_separada[2]);

            // Cria o objeto tipologia_atual da classe Tipologia
            Tipologia tipologia_atual = new Tipologia(id, descricao, preco_por_semana);

            // Adiciona o tipologiao_atual no array lista_tipologia
            lista_tipologia.add(tipologia_atual);
        }
        return lista_tipologia;
    }


    /**
     * Método que faz a leitura do ficheiro vendas_experiencias.csv
     * @param caminho_ficheiro é o caminho do ficheiro
     * @return Um array list que contém conteúdo do ficheiro vendas_experiencias.csv
     * @throws FileNotFoundException
     */
    public static ArrayList<VendaExperiencia> LerFicheiroCsvVendaExperiencia(String caminho_ficheiro) throws FileNotFoundException {
        // Inicializa o ficheiro e o leitor
        File ficheiro = new File(caminho_ficheiro);
        Scanner leitor = new Scanner(ficheiro);

        // Inicializa a lista de tipologias que será retornada pela função
        ArrayList<VendaExperiencia> lista_vendas_experiencias = new ArrayList<VendaExperiencia>();

        leitor.nextLine();  // Salta o cabeçalho
        while (leitor.hasNextLine()) {
            // Inicializa a variável linha e guarda o conteúdo da linha atual do ficheiro nela
            String linha = leitor.nextLine();

            // Inicializa o array linha_separada, divide o conteúdo da linha atual e guarda no array
            String[] linha_separada = linha.split(",");

            // Declara as variáveis que são os parâmetros para o objeto vendas_experiencias_atual da classe VendaExperiencia
            String id = linha_separada[0];
            String id_experiencia = linha_separada[1];
            String tipo_cliente = linha_separada[2];
            int ano = Integer.parseInt(linha_separada[3]);
            int mes = Integer.parseInt(linha_separada[4]);

            // Cria o objeto venda_experiencia_atual da classe VendaExperiencia
            VendaExperiencia venda_experiencia_atual = new VendaExperiencia(id, id_experiencia, tipo_cliente, ano, mes);

            // Adiciona o venda_experiencia_atual no array lista_vendas_experiencias
            lista_vendas_experiencias.add(venda_experiencia_atual);
        }
        return lista_vendas_experiencias;
    }
}
