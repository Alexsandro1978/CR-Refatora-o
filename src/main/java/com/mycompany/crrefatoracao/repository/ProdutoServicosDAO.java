package com.mycompany.crrefatoracao.repository;

import com.mycompany.crrefatoracao.entidade.ProdutosServicos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.Query;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.exception.ConstraintViolationException;

public class    ProdutoServicosDAO {
    EntityManager eManager;

    public void cadastrar(ProdutosServicos produtosServicos) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.persist(produtosServicos);
            eManager.getTransaction().commit();

            System.out.println("Produto ou Serviço cadastrado com sucesso!");

        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao tentar cadastrar o produto ou serviço");
        }
    }

    public void editar(ProdutosServicos produtosServicos) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.merge(produtosServicos);
            eManager.getTransaction().commit();

            System.out.println("Produto ou Serviço editado com sucesso!");

        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao tentar editar o produto ou serviço");
        }
    }

    public void excluir(ProdutosServicos produtosServicos) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.remove(produtosServicos);
            eManager.getTransaction().commit();

            System.out.println("Produto ou Serviço removido com sucesso!");

        } catch (PersistenceException e) {
            eManager.getTransaction().rollback();
            
            if(e.getCause() instanceof ConstraintViolationException) {
                System.out.println("Produto sendo usado em alguma relação. Retire-o para poder excluir");
            }
        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao excluir o produto ou serviço");
        }
    }

    public ProdutosServicos listarID(long idProdutosServicos) {
        try {
            eManager = JPAUtil.getEntityManager();

            ProdutosServicos produto = eManager.find(ProdutosServicos.class, idProdutosServicos);
            return produto;

        } catch (NullPointerException e) {
            System.out.println("Não houve retorno para essa busca");
            return null;
        }
    }

    public List<ProdutosServicos> listarTodos() {
        List<ProdutosServicos> lista = new ArrayList<>();

        try {
            eManager = JPAUtil.getEntityManager();

            Query consulta = eManager.createQuery("SELECT p FROM ProdutosServicos p", ProdutosServicos.class);
            lista = consulta.getResultList();

            return lista;

        } catch (Exception e) {
            System.out.println("Não houve retorno da lista de Produtos e Serviços");
            return lista;
        }
    }
}
