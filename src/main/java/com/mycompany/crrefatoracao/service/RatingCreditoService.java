package com.mycompany.crrefatoracao.service;

import com.mycompany.crrefatoracao.DTO.requisicao.RatingCreditoDTO;
import com.mycompany.crrefatoracao.entidade.RatingCredito;
import com.mycompany.crrefatoracao.repository.RatingCreditoDAO;
import java.util.List;

public class RatingCreditoService {

    private final RatingCreditoDAO ratingDAO;

    public RatingCreditoService() {
        this.ratingDAO = new RatingCreditoDAO();
    }

    public void salvar(RatingCreditoDTO dto) {
        RatingCredito ratingCredito = new RatingCredito(dto.getRatingCredito());
        ratingDAO.cadastrar(ratingCredito);
    }

    public void editar(Long id, RatingCreditoDTO dto) {
        RatingCredito ratingCredito = ratingDAO.listarID(id);

        if (ratingCredito != null) {
            ratingCredito.setRatingCredito(dto.getRatingCredito());
            ratingDAO.cadastrar(ratingCredito);
        }
    }

    public void excluir(long id) {
        RatingCredito rating = ratingDAO.listarID(id);
        if (rating != null) {
            ratingDAO.excluir(rating);
        }
    }

    public List<RatingCredito> listarTodos() {
        return ratingDAO.listarTodos();
    }

    public RatingCredito buscarPorId(long id) {
        return ratingDAO.listarID(id);
    }
}
