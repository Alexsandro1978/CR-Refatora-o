package com.mycompany.crrefatoracao.service;

import com.mycompany.crrefatoracao.entidade.Investimento;
import com.mycompany.crrefatoracao.repository.InvestimentoDAO;
import java.util.List;

public class InvestimentoService {

    private final InvestimentoDAO investimentoDAO;

    public InvestimentoService() {
        this.investimentoDAO = new InvestimentoDAO();
    }

    public List<Investimento> listarTodos() {
        return investimentoDAO.listarInvestimentos();
    }
}
