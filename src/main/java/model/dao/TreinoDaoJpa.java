package model.dao;

import jakarta.persistence.EntityManager;
import model.Exercicio;
import model.Treino;

import java.util.ArrayList;
import java.util.List;

public class TreinoDaoJpa implements InterfaceDao<Treino> {

    @Override
    public void incluir(Treino entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            em.getTransaction().begin();

            // garante que o aluno está no contexto do EntityManager
            if (entidade.getAluno() != null) {
                entidade.setAluno(em.merge(entidade.getAluno()));
            }

            // garante que cada exercício está no contexto do EntityManager
            if (entidade.getExercicios() != null && !entidade.getExercicios().isEmpty()) {
                List<Exercicio> gerenciados = new ArrayList<>();
                for (Exercicio ex : entidade.getExercicios()) {
                    gerenciados.add(em.merge(ex));
                }
                entidade.setExercicios(gerenciados);
            }

            em.persist(entidade);

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e; // propaga o erro
        } finally {
            em.close();
        }
    }

    @Override
    public void editar(Treino entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            em.getTransaction().begin();

            if (entidade.getAluno() != null) {
                entidade.setAluno(em.merge(entidade.getAluno()));
            }

            if (entidade.getExercicios() != null && !entidade.getExercicios().isEmpty()) {
                List<Exercicio> gerenciados = new ArrayList<>();
                for (Exercicio ex : entidade.getExercicios()) {
                    gerenciados.add(em.merge(ex));
                }
                entidade.setExercicios(gerenciados);
            }

            em.merge(entidade);

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void excluir(Treino entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            em.getTransaction().begin();
            Treino treino = em.find(Treino.class, entidade.getIdTreino());
            if (treino != null) {
                em.remove(treino);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Treino pesquisarPorId(int id) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            return em.find(Treino.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Treino> listar() throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Treino t", Treino.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Treino> listarTreino() throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            // A única mudança é nesta linha da consulta
            String jpql = "SELECT t FROM Treino t JOIN FETCH t.aluno";

            return em.createQuery(jpql, Treino.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Treino> pesquisarPorNome(String nome) throws Exception {
        return List.of();
    }

    // esse método é redundante, mas deixei pra compatibilidade com o seu código
    public List<Treino> listarTodos() {
        EntityManager em = ConnFactory.getEntityManager();
        List<Treino> result = em.createQuery(
                "SELECT t FROM Treino t JOIN FETCH t.aluno JOIN FETCH t.exercicios", Treino.class
        ).getResultList();
        em.close();
        return result;
    }

}
