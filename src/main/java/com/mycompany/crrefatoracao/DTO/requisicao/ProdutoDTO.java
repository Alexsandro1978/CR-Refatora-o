package com.mycompany.crrefatoracao.DTO.requisicao;

public class ProdutoDTO {
    private String produto;

    public ProdutoDTO() {
    }

    public ProdutoDTO(String produto ) {
        this.produto = produto;
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }
}
