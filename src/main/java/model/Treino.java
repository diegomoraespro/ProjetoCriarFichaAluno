package model;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Treino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idTreino;

    @Enumerated(EnumType.STRING) // Persiste o enum como texto (SEGUNDA, TERCA...)
    private DayOfWeek diaSemana;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.MERGE})
    @JoinTable(
            name = "treino_exercicio",
            joinColumns = @JoinColumn(name = "treino_id"),
            inverseJoinColumns = @JoinColumn(name = "exercicio_id")
    )
    private List<Exercicio> exercicios = new ArrayList<>();

    public Treino() {
    }

    public Treino(DayOfWeek diaSemana, Aluno aluno, List<Exercicio> exercicios) {
        this.diaSemana = diaSemana;
        this.aluno = aluno;
        this.exercicios = exercicios;
    }

    // --- GETTERS & SETTERS ---

    public int getIdTreino() {
        return idTreino;
    }

    public void setIdTreino(int idTreino) {
        this.idTreino = idTreino;
    }

    public DayOfWeek getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(DayOfWeek diaSemana) {
        this.diaSemana = diaSemana;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public List<Exercicio> getExercicios() {
        return exercicios;
    }

    public void setExercicios(List<Exercicio> exercicios) {
        this.exercicios = exercicios;
    }

    @Override
    public String toString() {
        return "Treino{" +
                "idTreino=" + idTreino +
                ", diaSemana=" + diaSemana +
                ", aluno=" + aluno +
                ", exercicios=" + exercicios +
                '}';
    }
}
