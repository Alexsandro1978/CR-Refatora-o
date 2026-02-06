package com.mycompany.crrefatoracao.repository;

import com.mycompany.crrefatoracao.entidade.RatingCredito;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.Query;
import org.hibernate.exception.ConstraintViolationException;

import java.util.ArrayList;
import java.util.List;

public class RatingCreditoDAO {

    EntityManager eManager;

    public void cadastrar(RatingCredito ratingCredito) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.persist(ratingCredito);
            eManager.getTransaction().commit();

            System.out.println("Rating de crédito cadastrado com sucesso!");
        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao tentar cadastrar o Rating de crétido");
        }
    }

    public void editar(RatingCredito ratingCredito) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.merge(ratingCredito);
            eManager.getTransaction().commit();

            System.out.println("Rating de crédito editado com sucesso!");

        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao tentar editar o Rating de crédito");
        }
    }

    public void excluir(RatingCredito rentingCredito) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.remove(rentingCredito);
            eManager.getTransaction().commit();

            System.out.println("Rating de crédito removido com sucesso!");
        } catch (PersistenceException e) {
            eManager.getTransaction().rollback();

            if (e.getCause() instanceof ConstraintViolationException) {
                System.out.println("Rating de Crédito usado em alguma relação. Retire-o para poder excluir");
            }
            
        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao excluir o Rating de crédito");
        }
    }

    public RatingCredito listarID(long idRantingCredito) {

        try {
            eManager = JPAUtil.getEntityManager();

            RatingCredito rc = eManager.find(RatingCredito.class, idRantingCredito);
            return rc;

        } catch (NullPointerException e) {
            System.out.println("Não houve retorno para essa busca");
            return null;
        }
    }

    public List<RatingCredito> listarTodos() {
        List<RatingCredito> lista = new ArrayList<>();

        try {
            eManager = JPAUtil.getEntityManager();

            Query consulta = eManager.createQuery("SELECT rc FROM RatingCredito rc", RatingCredito.class);
            lista = consulta.getResultList();

            return lista;

        } catch (Exception e) {
            System.out.println("Não houve retorno da lista de Rating de crédito");
            return lista;
        }
    }
}
