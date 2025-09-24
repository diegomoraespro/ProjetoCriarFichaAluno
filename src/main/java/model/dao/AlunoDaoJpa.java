package model.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import model.Aluno;
import java.util.List;

public class AlunoDaoJpa implements InterfaceDao<Aluno> {

    @Override
    public void incluir(Aluno entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entidade);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void editar(Aluno entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entidade); // Merge é usado para atualizar uma entidade existente.
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void excluir(Aluno entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            em.getTransaction().begin();
            // Garante que a entidade está no estado "managed" antes de remover
            if (!em.contains(entidade)) {
                entidade = em.merge(entidade);
            }
            em.remove(entidade);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Aluno> listarApenasAlunos() throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            // A consulta agora é mais simples, sem o JOIN FETCH.
            String jpql = "SELECT a FROM Aluno a ORDER BY a.nome";
            return em.createQuery(jpql, Aluno.class).getResultList();
        } finally {
            em.close();
        }
    }


    @Override
    public List<Aluno> listar() throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            // JOIN FETCH é ótimo para performance, pois carrega os treinos junto com os alunos.
            String jpql = "SELECT a FROM Aluno a LEFT JOIN FETCH a.treinos ORDER BY a.nome";
            return em.createQuery(jpql, Aluno.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Aluno pesquisarPorId(int id) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            // find é a forma mais eficiente de buscar pela chave primária.
            return em.find(Aluno.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Aluno> pesquisarPorNome(String nome) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            String jpql = "SELECT a FROM Aluno a WHERE a.nome LIKE :nome ORDER BY a.nome";
            TypedQuery<Aluno> query = em.createQuery(jpql, Aluno.class);
            query.setParameter("nome", "%" + nome + "%"); // Usa o LIKE para buscas parciais
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // Seu método pesquisarPorMatricula já estava ótimo!
    public Aluno pesquisarPorMatricula(String matricula) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            String jpql = "SELECT a FROM Aluno a WHERE a.matricula = :mat";
            TypedQuery<Aluno> query = em.createQuery(jpql, Aluno.class);
            query.setParameter("mat", matricula);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null; // Retorna nulo se não encontrar, o que é o esperado.
        } finally {
            em.close();
        }
    }
}