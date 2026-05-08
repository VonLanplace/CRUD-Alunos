package edu.fatec.poo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class AlunoControl {

    private ObservableList<Aluno> alunos = FXCollections.observableArrayList();

    public void adicionar(Aluno a) {
        System.out.println("ADICIONAR");
        if (a.getNome() != null && !a.getNome().isEmpty())
            alunos.add(a);
    }

    public List<Aluno> pesqusarPorNome(String nome) {
        ArrayList<Aluno> pesquisa = new ArrayList<>();
        for (Aluno a : alunos) {
            if (a.getNome() != null && a.getNome().contains(nome)) {
                pesquisa.add(a);
            }
        }
        return pesquisa;
    }

    public ObservableList<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(ObservableList<Aluno> alunos) {
        this.alunos = alunos;
    }
}
