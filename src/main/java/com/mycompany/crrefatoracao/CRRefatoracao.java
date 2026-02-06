package com.mycompany.crrefatoracao;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.crrefatoracao.DTO.requisicao.cadastroDTO;
import com.mycompany.crrefatoracao.repository.EmpresaDAO;
import com.mycompany.crrefatoracao.repository.InvestimentoDAO;
import com.mycompany.crrefatoracao.repository.ProdutoServicosDAO;
import com.mycompany.crrefatoracao.repository.RatingCreditoDAO;
import com.mycompany.crrefatoracao.repository.UsuarioDAO;
import com.mycompany.crrefatoracao.service.RelacionamentoService;

public class CRRefatoracao {

    public static void main(String[] args) {

        // Teste com a funçao Principal que e cadastrar um novo relacionamento
        // E preciso alterar no persistence.xml a senha e usuario para atender ao configurado.
        // Criar o banco de dados com os dados previamente cadastrados antes de tentar cadastrar um novo relacionamento.

        EmpresaDAO empresaDAO = new EmpresaDAO();
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        RatingCreditoDAO ratingCreditoDAO = new RatingCreditoDAO();
        ProdutoServicosDAO produtoServicosDAO = new ProdutoServicosDAO();
        InvestimentoDAO investimentoDAO = new InvestimentoDAO();

        RelacionamentoService relacionamentoService = new RelacionamentoService(empresaDAO, usuarioDAO,
                ratingCreditoDAO,
                produtoServicosDAO, investimentoDAO);

        List<String> investimentosSelecionados = new ArrayList<>();
        investimentosSelecionados.add("CDB");
        investimentosSelecionados.add("Fundos");

        List<String> produtosServicosSelecionados = new ArrayList<>();
        produtosServicosSelecionados.add("Aciden. Pessoas/PM");
        produtosServicosSelecionados.add("Consórcio");
        produtosServicosSelecionados.add("Cartões Ativação");
        produtosServicosSelecionados.add("Rapidex");
        produtosServicosSelecionados.add("Vida - PU");

        cadastroDTO cadastroDTO = new cadastroDTO();
        cadastroDTO.setNomeEmpresa("Empresa Tech Refatorada");
        cadastroDTO.setCnpj("29432654000100");
        cadastroDTO.setConta("12345678");
        cadastroDTO.setTelefone("11999998888");
        cadastroDTO.setEmail("contato@empresa.com.br");
        cadastroDTO.setUsuario(1L);
        cadastroDTO.setSocio1("Ana Silva");
        cadastroDTO.setCnpj1("47535804000");
        cadastroDTO.setSocio2("Bruno Oliveira");
        cadastroDTO.setCnpj2("25359141042");
        cadastroDTO.setInvestimentosSelecionados(investimentosSelecionados);
        cadastroDTO.setRatingCredito("AA");
        cadastroDTO.setProdutosServicosSelecionados(produtosServicosSelecionados);
        cadastroDTO.setTemChequeEspecial(true);

        System.out.println("Chegou aqui");
        relacionamentoService.cadastrarRelacionamento(cadastroDTO);

    }
}
