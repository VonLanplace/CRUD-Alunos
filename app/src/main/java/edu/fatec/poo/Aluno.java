package edu.fatec.poo;

import java.time.LocalDate;
import java.util.UUID;

public class Aluno {
    private UUID id;
    private String ra;
    private String nome;
    private LocalDate nascimento;

    public Aluno() {
    }

    public Aluno(UUID id, String ra, String nome, LocalDate nascimento) {
        this.id = id;
        this.ra = ra;
        this.nome = nome;
        this.nascimento = nascimento;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }

    public Integer getIdade() {
        if (this.nascimento == null) return null;
        return (int) java.time.temporal.ChronoUnit.YEARS.between(this.nascimento, LocalDate.now());
    }
}
