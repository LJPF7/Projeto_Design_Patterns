package controllers;

import models.Experiencia;
import models.GuiaExperiencia;
import models.VendaExperiencia;
import repositories.ExperienciaRepository;
import repositories.GuiaExperienciaRepository;
import repositories.VendaExperienciaRepository;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;

public class GuiaExperienciaController {
    private ExperienciaRepository experiencia_repository;
    private VendaExperienciaRepository venda_experiencia_repository;


    public GuiaExperienciaController() throws FileNotFoundException {
        this.venda_experiencia_repository = new VendaExperienciaRepository();
        this.experiencia_repository = new ExperienciaRepository();
    }


    /**
     * Método que consulta
     * @param id_guia_autenticado é o identificador do gui que autenticou-se
     * @return Um array list com vendas de experiências
     */
    public ArrayList<VendaExperiencia> consultarHistoricoExperiencias(String id_guia_autenticado) {
        ArrayList<VendaExperiencia> venda_experiencia_consulta = new ArrayList<VendaExperiencia>();
        ArrayList<String> id_experiencia_guia_autenticado = new ArrayList<String>();

        // Busca o id da experiência do guia autenticado
        for (Experiencia experiencia_atual : this.experiencia_repository.getLista_experiencias()) {
            if (experiencia_atual.getId_guia_experiencia().equals(id_guia_autenticado)) {
                id_experiencia_guia_autenticado.add(experiencia_atual.getId());
            }
        }

        // Usa o id da experiência para buscar a venda de experiência associada ao guia
        for (VendaExperiencia venda_experiencia_atual : this.venda_experiencia_repository.getLista_vendas_experiencias()) {
            if ((id_experiencia_guia_autenticado).contains(venda_experiencia_atual.getId_experiencia())) {
                venda_experiencia_consulta.add(venda_experiencia_atual);
            }
        }
        return venda_experiencia_consulta;
    }


    /**
     * Função que conta o total de adultos
     * @param id_guia_autenticado é o identificador do gui que autenticou-se
     * @return um inteiro que é o total de adultos
     */
    public int totalAdultos(String id_guia_autenticado) {

        ArrayList<VendaExperiencia> venda_experiencia_consulta = consultarHistoricoExperiencias(id_guia_autenticado);

        int numero_adultos = 0;

        // Calcula o total de adultos associados a uma venda de experiência do guia autenticado
        for (VendaExperiencia venda_experiencia_atual : venda_experiencia_consulta) {
            if (venda_experiencia_atual.getTipo_cliente().equals("adulto")) {
                numero_adultos++;
            }
        }
        return numero_adultos;
    }


    /**
     * Função que conta o total de crianças
     * @param id_guia_autenticado é o identificador do gui que autenticou-se
     * @return Um inteiro que é o total de crianças
     */
    public int totalCriancas(String id_guia_autenticado) {
        ArrayList<VendaExperiencia> venda_experiencia_consulta = consultarHistoricoExperiencias(id_guia_autenticado);
        int numero_criancas = 0;

        for (VendaExperiencia venda_experiencia_atual : venda_experiencia_consulta) {
            if (venda_experiencia_atual.getTipo_cliente().equals("crianca")) {
                numero_criancas++;
            }
        }
        return numero_criancas;
    }


    /**
     * Função que calcula o total arrecadado de vendas de experiências
     * @param id_guia_autenticado é o identificador do gui que autenticou-se
     * @return Um double que é o total arrecadado
     */
    public double totalArrecadado(String id_guia_autenticado) {
       double total = 0;
       // Declara um array list que contém o resultado das experiências que estão associadas ao guia passado no parâmetro
       ArrayList<VendaExperiencia> venda_experiencia_guia_autenticado = consultarHistoricoExperiencias(id_guia_autenticado);

       // Este for each guarda item a item do conteúdo do array list
        for (VendaExperiencia venda_experiencia_atual : venda_experiencia_guia_autenticado) {

            // Este for each pesquisa o valor de cada tipo de cliente que está associado à experiência do gui passado no parâmetro
            for (Experiencia experiencia_atual : this.experiencia_repository.getLista_experiencias()) {
                if (venda_experiencia_atual.getId_experiencia().equals(experiencia_atual.getId())) {
                    if (venda_experiencia_atual.getTipo_cliente().equals("adulto")) {  // Pega o valor o preço do adulto
                        total += experiencia_atual.getPreco_adulto();
                    }
                    else if (venda_experiencia_atual.getTipo_cliente().equals("crianca")) {  // Pega o valor do preço da criança
                        total += experiencia_atual.getPreco_crianca();
                    }
                }
            }
        }
        return total;
    }
}
