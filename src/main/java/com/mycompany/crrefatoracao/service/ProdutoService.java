package com.mycompany.crrefatoracao.service;

import com.mycompany.crrefatoracao.DTO.requisicao.ProdutoDTO;
import com.mycompany.crrefatoracao.entidade.ProdutosServicos;
import com.mycompany.crrefatoracao.repository.ProdutoServicosDAO;
import java.util.List;

public class ProdutoService {

    private final ProdutoServicosDAO produtosDAO;

    public ProdutoService() {
        this.produtosDAO = new ProdutoServicosDAO();
    }

    public void salvar(ProdutoDTO dto) {

        ProdutosServicos produto = new ProdutosServicos(
                dto.getProduto()
        );
        produtosDAO.cadastrar(produto);
    }

    public void editar(Long id, ProdutoDTO dto) {
        ProdutosServicos produtoEditar = buscarPorId(id);
        produtoEditar.setProduto_servico(dto.getProduto());

        produtosDAO.editar(produtoEditar);
    }

    public void excluir(long id) {
        ProdutosServicos produto = produtosDAO.listarID(id);
        if (produto != null) {
            produtosDAO.excluir(produto);
        } else {
            System.out.println("Não foi possível excluir: Produto não encontrado.");
        }
    }

    public ProdutosServicos buscarPorId(long id) {
        return produtosDAO.listarID(id);
    }

    public List<ProdutosServicos> listarTudo() {
        return produtosDAO.listarTodos();
    }
}
