/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;



public class DaoFactory {

    public static ExercicioDaoJpa novoExercicioDao() throws Exception {
        return new ExercicioDaoJpa();
    }
    public static AlunoDaoJpa novoAlunoDao() throws Exception {
        return new AlunoDaoJpa();
    }
    public static TreinoDaoJpa novoTreinoDao() throws Exception {
        return new TreinoDaoJpa();
    }
}
