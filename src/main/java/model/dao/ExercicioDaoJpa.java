package model.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction; // Import necessário para o rollback
import java.util.List;
import model.Exercicio;

public class ExercicioDaoJpa implements InterfaceDao<Exercicio> {

    @Override
    public void incluir(Exercicio entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        EntityTransaction transaction = em.getTransaction(); // Pega o objeto de transação
        try {
            transaction.begin();
            em.persist(entidade);
            transaction.commit();
        } catch (Exception e) {
            // Se a transação estiver ativa e ocorrer um erro, desfazemos tudo (rollback)
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e; // Lança a exceção para a camada superior saber do erro
        } finally {
            em.close();
        }
    }

    @Override
    public void editar(Exercicio entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(entidade);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void excluir(Exercicio entidade) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            // É crucial encontrar a entidade no contexto atual antes de remover
            Exercicio exercicioGerenciado = em.find(Exercicio.class, entidade.getIdExercicio());
            if (exercicioGerenciado != null) {
                em.remove(exercicioGerenciado);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Exercicio> listar() throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            // CORREÇÃO: Transação explícita não é necessária para uma consulta de leitura.
            // A consulta JPQL "FROM Exercicio" é mais simples e eficiente.
            return em.createQuery("SELECT e FROM Exercicio e", Exercicio.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Exercicio> pesquisarPorNome(String nome) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT e FROM Exercicio e WHERE LOWER(e.nome) LIKE :nome", Exercicio.class)
                    .setParameter("nome", "%" + nome.toLowerCase() + "%")
                    .getResultList();
        } finally {
            em.close();
        }
    }



    @Override
    public Exercicio pesquisarPorId(int id) throws Exception {
        EntityManager em = ConnFactory.getEntityManager();
        try {
            // CORREÇÃO: Transação explícita não é necessária para um 'find'.
            return em.find(Exercicio.class, id);
        } finally {
            em.close();
        }
    }
}