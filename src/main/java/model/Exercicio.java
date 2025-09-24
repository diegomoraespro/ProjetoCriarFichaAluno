package model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
public class Exercicio {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idExercicio;
    private String nome;

    @ManyToMany(mappedBy = "exercicios")
    private List<Treino> treinos = new ArrayList<>();

    public Exercicio() {
    }

    public Exercicio(String nome) {

        this.nome = nome;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdExercicio() {
        return idExercicio;
    }

    public void setIdExercicio(int idExercicio) {
        this.idExercicio = idExercicio;
    }

    public List<Treino> getTreinos() {
        return treinos;
    }

    public void setTreinos(List<Treino> treinos) {
        this.treinos = treinos;
    }

    @Override
    public String toString() {
        return "Exercicio{" +
                "idExercicio=" + idExercicio +
                ", nome='" + nome + '\'' +
                ", treinos=" + treinos +
                '}';
    }
}

