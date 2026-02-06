package com.mycompany.crrefatoracao.repository;

import com.mycompany.crrefatoracao.entidade.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private EntityManager eManager;

    public Usuario login(String nomeUusuario, String senha) {
        eManager = JPAUtil.getEntityManager();
        Usuario usuario;

        try {
            TypedQuery<Usuario> consulta = eManager.createQuery("SELECT u From Usuario u where u.nome_usuario = :usuario AND u.senha_usuario  =:senha", Usuario.class);
            consulta.setParameter("usuario", nomeUusuario);
            consulta.setParameter("senha", senha);
            usuario = consulta.getSingleResult();
            return usuario;
        } catch (NoResultException e) {
            System.out.println("Nome de usuário ou senha incorretos");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro ao tentar realizar login");
        }
        return null;
    }

    public void cadastrar(Usuario usuario) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.persist(usuario);
            eManager.getTransaction().commit();

            System.out.println("Novo usuário cadastrado com sucesso!");

        } catch (Exception e) {

            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao tentar cadastrar o usuário");
        }
    }

    public void editar(Usuario usuario) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.merge(usuario);
            eManager.getTransaction().commit();

            System.out.println("Informações do usuário editadas com sucesso!");

        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao tentar editar as informações de usuário");
        }
    }

    public void excluir(Usuario usuario) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.remove(usuario);
            eManager.getTransaction().commit();

            System.out.println("Usuário removido com sucesso!");

        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao excluir o usuário");
        }
    }

    public Usuario listarID(long idUsuario) {
        try {
            eManager = JPAUtil.getEntityManager();

            Usuario usuario = eManager.find(Usuario.class, idUsuario);
            return usuario;

        } catch (NullPointerException e) {
            System.out.println("Usuário não encontrado");
            return null;
        }
    }

    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();

        try {
            eManager = JPAUtil.getEntityManager();

            Query consulta = eManager.createQuery("SELECT u FROM Usuario u", Usuario.class);
            lista = consulta.getResultList();

            return lista;

        } catch (Exception e) {
            System.out.println("Não houve retorno da lista de usuários");
            System.out.println(e);
            return lista;
        }
    }
}
