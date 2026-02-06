package com.mycompany.crrefatoracao.repository;

import com.mycompany.crrefatoracao.entidade.Investimento;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

import java.util.ArrayList;
import java.util.List;

public class InvestimentoDAO {

    EntityManager eManager;

    public List<Investimento> listarInvestimentos() {
        List<Investimento> lista = new ArrayList<>();

        try {
            eManager = JPAUtil.getEntityManager();

            Query consulta = eManager.createQuery("SELECT i FROM Investimento i", Investimento.class);
            lista = consulta.getResultList();

            return lista;

        } catch (Exception e) {
            System.out.println("Não houve retorno da lista de Investimentos");
            return lista;
        }
    }
}
