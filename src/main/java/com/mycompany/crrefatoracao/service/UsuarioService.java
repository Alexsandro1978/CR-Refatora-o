package com.mycompany.crrefatoracao.service;

import com.mycompany.crrefatoracao.DTO.requisicao.LoginDTO;
import com.mycompany.crrefatoracao.DTO.requisicao.UsuarioDTO;
import com.mycompany.crrefatoracao.DTO.resposta.UsuarioRespostaDTO;
import com.mycompany.crrefatoracao.entidade.Usuario;
import com.mycompany.crrefatoracao.repository.UsuarioDAO;
import java.util.ArrayList;
import java.util.List;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public UsuarioRespostaDTO autenticar(LoginDTO loginDTO) {
        // Por enquanto removi a criptografia para facilitar o cadastro e login no teste
        Usuario usuario = usuarioDAO.login(loginDTO.getUsuario(), loginDTO.getSenha());

        UsuarioRespostaDTO dto = new UsuarioRespostaDTO();
        dto.setId_usuario(usuario.getId_usuario());
        dto.setNome_usuario(usuario.getNome_usuario());
        dto.setTipo_usuario(usuario.getTipo_usuario());

        return dto;
    }

    public void salvar(UsuarioDTO dto) {
        Usuario usuario = new Usuario();

        usuario.setNome_usuario(dto.getNome_usuario());

        // Por enquanto removi a criptografia para facilitar o cadastro e login no teste
        usuario.setSenha_usuario(dto.getSenha_usuario());
        usuario.setTipo_usuario(dto.getTipo_usuario());

        usuarioDAO.cadastrar(usuario);
    }

    public void editar(Long idUsuario, UsuarioDTO dto) {
        Usuario usuario = usuarioDAO.listarID(idUsuario);

        if (usuario != null) {
            usuario.setNome_usuario(dto.getNome_usuario());
            usuario.setSenha_usuario(dto.getSenha_usuario());
            usuario.setTipo_usuario(dto.getTipo_usuario());
        }

        usuarioDAO.editar(usuario);
    }

    public List<UsuarioRespostaDTO> listarTodosFormatado() {
        List<Usuario> usuarios = usuarioDAO.listarTodos();
        List<UsuarioRespostaDTO> usuariosResposta = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            UsuarioRespostaDTO dto = new UsuarioRespostaDTO();

            dto.setId_usuario(usuario.getId_usuario());
            dto.setNome_usuario(usuario.getNome_usuario());
            dto.setTipo_usuario(usuario.getTipo_usuario());

            usuariosResposta.add(dto);
        }

        return usuariosResposta;
    }

    public UsuarioRespostaDTO buscarPorId(long id) {
        Usuario usuario = usuarioDAO.listarID(id);

        UsuarioRespostaDTO dto = new UsuarioRespostaDTO();
        dto.setId_usuario(usuario.getId_usuario());
        dto.setNome_usuario(usuario.getNome_usuario());
        dto.setTipo_usuario(usuario.getTipo_usuario());

        return dto;
    }

}
