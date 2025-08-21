package com.java.sga.model;

public class Professor extends Pessoa {
    private String disciplina;
    private String listaTurmas;

    //Construtores

    public Professor(String nome, String matricula) {
        super(nome, matricula);
    }

    //Getters e Setters

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina; 
    }

    public String getListaTurmas() {
        return listaTurmas;
    }

    public void setListaTurmas(String listaTurmas) {
        this.listaTurmas = listaTurmas; 
    }
}

