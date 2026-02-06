package com.mycompany.crrefatoracao.DTO.requisicao;

import java.util.List;

public class cadastroDTO {

    private String nomeEmpresa;
    private String cnpj;
    private String conta;
    private String telefone;
    private String email;
    private String socio1;
    private String cnpj1;
    private String socio2;
    private String cnpj2;
    private List<String> investimentosSelecionados;
    private List<String> produtosServicosSelecionados;
    private String ratingCredito;
    private boolean temChequeEspecial;
    private Long usuario;

    public cadastroDTO(String nomeEmpresa, String cnpj, String conta, String telefone, String email, String socio1,
            String cnpj1, String socio2, String cnpj2, List<String> investimentosSelecionados,
            List<String> produtosServicosSelecionados, String ratingCredito, boolean temChequeEspecial, Long usuario) {
        this.nomeEmpresa = nomeEmpresa;
        this.cnpj = cnpj;
        this.conta = conta;
        this.telefone = telefone;
        this.email = email;
        this.socio1 = socio1;
        this.cnpj1 = cnpj1;
        this.socio2 = socio2;
        this.cnpj2 = cnpj2;
        this.investimentosSelecionados = investimentosSelecionados;
        this.produtosServicosSelecionados = produtosServicosSelecionados;
        this.ratingCredito = ratingCredito;
        this.temChequeEspecial = temChequeEspecial;
        this.usuario = usuario;
    }

    public cadastroDTO() {
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getConta() {
        return conta;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSocio1() {
        return socio1;
    }

    public void setSocio1(String socio1) {
        this.socio1 = socio1;
    }

    public String getCnpj1() {
        return cnpj1;
    }

    public void setCnpj1(String cnpj1) {
        this.cnpj1 = cnpj1;
    }

    public String getSocio2() {
        return socio2;
    }

    public void setSocio2(String socio2) {
        this.socio2 = socio2;
    }

    public String getCnpj2() {
        return cnpj2;
    }

    public void setCnpj2(String cnpj2) {
        this.cnpj2 = cnpj2;
    }

    public List<String> getInvestimentosSelecionados() {
        return investimentosSelecionados;
    }

    public void setInvestimentosSelecionados(List<String> investimentosSelecionados) {
        this.investimentosSelecionados = investimentosSelecionados;
    }

    public List<String> getProdutosServicosSelecionados() {
        return produtosServicosSelecionados;
    }

    public void setProdutosServicosSelecionados(List<String> produtosServicosSelecionados) {
        this.produtosServicosSelecionados = produtosServicosSelecionados;
    }

    public String getRatingCredito() {
        return ratingCredito;
    }

    public void setRatingCredito(String ratingCredito) {
        this.ratingCredito = ratingCredito;
    }

    public boolean isTemChequeEspecial() {
        return temChequeEspecial;
    }

    public void setTemChequeEspecial(boolean temChequeEspecial) {
        this.temChequeEspecial = temChequeEspecial;
    }

    public void setUsuario(Long usuario) {
        this.usuario = usuario;
    }

    public Long getUsuario() {
        return usuario;
    }
}
