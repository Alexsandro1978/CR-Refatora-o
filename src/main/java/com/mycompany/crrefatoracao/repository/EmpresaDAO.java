package com.mycompany.crrefatoracao.repository;

import com.mycompany.crrefatoracao.entidade.Empresa;
import com.mycompany.crrefatoracao.entidade.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

public class EmpresaDAO {
    private EntityManager eManager;

    public void cadastrar(Empresa empresa) {
        try {
            eManager = JPAUtil.getEntityManager();

            eManager.getTransaction().begin();
            eManager.persist(empresa);
            eManager.getTransaction().commit();

            System.out.println("Novo cadastro realizado com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao tentar cadastrar os dados");
        }
    }
    
    public void editar(Empresa empresa) {
        try {
            eManager = JPAUtil.getEntityManager();
            
            eManager.getTransaction().begin();
            eManager.merge(empresa);
            eManager.getTransaction().commit();
            
            System.out.println("Cadastro atualizado com sucesso!");
            
        } catch (Exception e) {
            eManager.getTransaction().rollback();
            System.out.println("Ocorreu um erro ao tentar editar os dados");
        }
    }



    public Empresa listarID(long idEmpresa) {
        Empresa empresa = new Empresa();
        
        try {
            eManager = JPAUtil.getEntityManager();

            String JPQL = "SELECT e FROM Empresa e " +
              "LEFT JOIN FETCH e.produtosServicos " +
              "LEFT JOIN FETCH e.investimento " +
              "LEFT JOIN FETCH e.socio " +
              "LEFT JOIN FETCH e.usuario " +
              "LEFT JOIN FETCH e.ratingCredito " +
              "WHERE e.id_empresa = :id";
            
            TypedQuery<Empresa> consulta = eManager.createQuery(JPQL, Empresa.class);
            consulta.setParameter("id", idEmpresa);
            
            empresa = consulta.getSingleResult();
            return empresa;

        } catch (Exception e) {
            System.out.println("Não houve retorno da lista de usuários");
            return empresa;
        }
    }


    public List<Empresa> listarComFiltro(Usuario usuario, String filtro, String valorFiltro) {
        List<Empresa> lista = new ArrayList<>();
        
         try {
            eManager = JPAUtil.getEntityManager();
            String consultaBase = "SELECT e FROM Empresa e JOIN e.socio s JOIN FETCH e.usuario WHERE 1=1";
            
            if (!usuario.getTipo_usuario().equals("Administrador")) {
                consultaBase += " AND e.usuario = :usuario";
            }

             switch (filtro) {
                 case "CPF do Sócio":
                 case "CNPJ do Sócio":
                     consultaBase += " AND s.cpfcnpj_socio = :valorFiltro";
                     break;
                 case "CNPJ da Empresa":
                     consultaBase += " AND sad.cnpj_empresa = :valorFiltro";
                     break;
                 case "Conta":
                     consultaBase += " AND e.conta = :valorFiltro";
                     break;
             }

            Query consulta = eManager.createQuery(consultaBase, Empresa.class);
            
            if (!usuario.getTipo_usuario().equals("Administrador")) {
                consulta.setParameter("usuario", usuario);
            }

            if (!filtro.equals("Todos")) {
                 consulta.setParameter("valorFiltro", valorFiltro);
            }

            lista = consulta.getResultList();
            return lista;

        } catch (Exception e) {
            System.out.println("Não houve retorno da lista de cadastros");
        }
         
        return lista;
    }
}
