package com.mycompany.crrefatoracao.service;

import com.mycompany.crrefatoracao.DTO.requisicao.cadastroDTO;
import com.mycompany.crrefatoracao.DTO.resposta.EmpresaRespostaDTO;
import com.mycompany.crrefatoracao.DTO.resposta.SocioDTO;
import com.mycompany.crrefatoracao.entidade.Empresa;
import com.mycompany.crrefatoracao.entidade.Investimento;
import com.mycompany.crrefatoracao.entidade.ProdutosServicos;
import com.mycompany.crrefatoracao.entidade.RatingCredito;
import com.mycompany.crrefatoracao.entidade.Socio;
import com.mycompany.crrefatoracao.entidade.Usuario;
import com.mycompany.crrefatoracao.repository.EmpresaDAO;
import com.mycompany.crrefatoracao.repository.InvestimentoDAO;
import com.mycompany.crrefatoracao.repository.ProdutoServicosDAO;
import com.mycompany.crrefatoracao.repository.RatingCreditoDAO;
import com.mycompany.crrefatoracao.repository.UsuarioDAO;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RelacionamentoService {

    private EmpresaDAO empresaDAO;
    private UsuarioDAO usuarioDAO;
    private RatingCreditoDAO ratingCreditoDAO;
    private ProdutoServicosDAO produtoServicosDAO;
    private InvestimentoDAO investimentoDAO;

    public RelacionamentoService(EmpresaDAO empresaDAO, UsuarioDAO usuarioDAO, RatingCreditoDAO ratingCreditoDAO,
            ProdutoServicosDAO produtoServicosDAO, InvestimentoDAO investimentoDAO) {
        this.empresaDAO = empresaDAO;
        this.usuarioDAO = usuarioDAO;
        this.ratingCreditoDAO = ratingCreditoDAO;
        this.produtoServicosDAO = produtoServicosDAO;
        this.investimentoDAO = investimentoDAO;
    }

    public void cadastrarRelacionamento(cadastroDTO cadastroDTO) {
        List<Investimento> listaInvestimento = investimentoDAO.listarInvestimentos();
        Usuario usuario = usuarioDAO.listarID(cadastroDTO.getUsuario());
        List<RatingCredito> listaRatingCredito = ratingCreditoDAO.listarTodos();

        Empresa novoCadastro = new Empresa(
                cadastroDTO.getNomeEmpresa(), cadastroDTO.getCnpj(), cadastroDTO.getConta(), cadastroDTO.getTelefone(),
                cadastroDTO.getEmail());

        novoCadastro.setUsuario(usuario);

        novoCadastro.setCrot(cadastroDTO.isTemChequeEspecial() ? "SIM" : "NÃO");

        novoCadastro.getSocio().add(new Socio(cadastroDTO.getSocio1(), cadastroDTO.getCnpj1()));
        novoCadastro.getSocio().add(new Socio(cadastroDTO.getSocio2(), cadastroDTO.getCnpj2()));

        cadastroDTO.getInvestimentosSelecionados().forEach(nomeInvestimento -> {
            listaInvestimento.stream()
                    .filter(i -> i.getInvestimento().equals(nomeInvestimento))
                    .findFirst()
                    .ifPresent(novoCadastro.getInvestimento()::add);
        });

        listaRatingCredito.stream()
                .filter(rc -> rc.getRatingCredito().equals(cadastroDTO.getRatingCredito()))
                .findFirst()
                .ifPresent(novoCadastro::setRatingCredito);

        List<ProdutosServicos> listaProdutoServicos = produtoServicosDAO.listarTodos();
        cadastroDTO.getProdutosServicosSelecionados().forEach(nomeProdutoServico -> {
            listaProdutoServicos.stream()
                    .filter(ps -> ps.getProduto_servico().equals(nomeProdutoServico))
                    .findFirst()
                    .ifPresent(novoCadastro.getProdutosServicos()::add);
        });

        empresaDAO.cadastrar(novoCadastro);
    }

    public void editarRelacionamento(Long idCadastro, cadastroDTO cadastroDTO) {

        Empresa empresaExistente = empresaDAO.listarID(idCadastro);

        if (empresaExistente != null) {

            empresaExistente.setNome_empresa(cadastroDTO.getNomeEmpresa());
            empresaExistente.setCnpj_empresa(cadastroDTO.getCnpj());
            empresaExistente.setConta(cadastroDTO.getConta());
            empresaExistente.setTelefone(cadastroDTO.getTelefone());
            empresaExistente.setEmail(cadastroDTO.getEmail());
            empresaExistente.setCrot(cadastroDTO.isTemChequeEspecial() ? "SIM" : "NÃO");

            Usuario usuario = usuarioDAO.listarID(cadastroDTO.getUsuario());
            empresaExistente.setUsuario(usuario);

            empresaExistente.getSocio().clear();
            empresaExistente.getSocio().add(new Socio(cadastroDTO.getSocio1(), cadastroDTO.getCnpj1()));
            empresaExistente.getSocio().add(new Socio(cadastroDTO.getSocio2(), cadastroDTO.getCnpj2()));

            List<Investimento> listaInvestimento = investimentoDAO.listarInvestimentos();
            empresaExistente.getInvestimento().clear();
            cadastroDTO.getInvestimentosSelecionados().forEach(nomeInvestimento -> {
                listaInvestimento.stream()
                        .filter(i -> i.getInvestimento().equals(nomeInvestimento))
                        .findFirst()
                        .ifPresent(empresaExistente.getInvestimento()::add);
            });

            List<RatingCredito> listaRatingCredito = ratingCreditoDAO.listarTodos();
            listaRatingCredito.stream()
                    .filter(rc -> rc.getRatingCredito().equals(cadastroDTO.getRatingCredito()))
                    .findFirst()
                    .ifPresent(empresaExistente::setRatingCredito);

            empresaDAO.editar(empresaExistente);
        }
    }

    public EmpresaRespostaDTO buscarPorIdFormatado(long id) {
        Empresa empresa = empresaDAO.listarID(id);

        if (empresa == null || empresa.getId_empresa() == 0) {
            return null;
        }

        EmpresaRespostaDTO dto = new EmpresaRespostaDTO();

        dto.setId(empresa.getId_empresa());
        dto.setNomeEmpresa(empresa.getNome_empresa());
        dto.setCnpj(empresa.getCnpj_empresa());
        dto.setConta(empresa.getConta());
        dto.setEmail(empresa.getEmail());

        if (empresa.getUsuario() != null) {
            dto.setNomeUsuarioResponsavel(empresa.getUsuario().getNome_usuario());
        }

        if (empresa.getRatingCredito() != null) {
            dto.setRatingDescricao(empresa.getRatingCredito().getRatingCredito());
        }

        List<String> nomesInvestimentos = empresa.getInvestimento().stream()
                .map(Investimento::getInvestimento)
                .collect(Collectors.toList());
        dto.setNomesInvestimentos(nomesInvestimentos);

        if (empresa.getSocio() != null) {
            List<SocioDTO> listaSociosDTO = empresa.getSocio().stream()
                    .map(s -> {
                        SocioDTO socioDto = new SocioDTO();
                        socioDto.setNome_socio(s.getNome_socio());
                        socioDto.setCpfcnpj_socio(s.getCpfcnpj_socio());
                        return socioDto;
                    })
                    .collect(Collectors.toList());

            dto.setSocios(listaSociosDTO);
        }

        return dto;
    }

    public List<EmpresaRespostaDTO> listarFiltrando(Long usuarioId, String filtro, String valor) {
        Usuario usuario = usuarioDAO.listarID(usuarioId);

        List<Empresa> empresas = empresaDAO.listarComFiltro(usuario, filtro, valor);
        List<EmpresaRespostaDTO> listaCadastros = new ArrayList<>();

        EmpresaRespostaDTO dto = new EmpresaRespostaDTO();

        for (Empresa empresa : empresas) {
            dto.setId(empresa.getId_empresa());
            dto.setNomeEmpresa(empresa.getNome_empresa());
            dto.setCnpj(empresa.getCnpj_empresa());
            dto.setConta(empresa.getConta());
            dto.setEmail(empresa.getEmail());

            if (empresa.getUsuario() != null) {
                dto.setNomeUsuarioResponsavel(empresa.getUsuario().getNome_usuario());
            }

            if (empresa.getRatingCredito() != null) {
                dto.setRatingDescricao(empresa.getRatingCredito().getRatingCredito());
            }

            List<String> nomesInvestimentos = empresa.getInvestimento().stream()
                    .map(Investimento::getInvestimento)
                    .collect(Collectors.toList());
            dto.setNomesInvestimentos(nomesInvestimentos);

            if (empresa.getSocio() != null) {
                List<SocioDTO> listaSociosDTO = empresa.getSocio().stream()
                        .map(s -> {
                            SocioDTO socioDto = new SocioDTO();
                            socioDto.setNome_socio(s.getNome_socio());
                            socioDto.setCpfcnpj_socio(s.getCpfcnpj_socio());
                            return socioDto;
                        })
                        .collect(Collectors.toList());

                dto.setSocios(listaSociosDTO);
            }

            listaCadastros.add(dto);
        }
        return listaCadastros;
    }

}
