package com.java.sga.model;


public class Aluno extends Pessoa {
    private Double listaNotas;
    private String turma;

    //Construtor

    public Aluno(String matricula, String nome) {
        super(nome, matricula);
    }       

    //Getters e Setters 

    public Double getListaNotas() {
        return listaNotas;
    }

    public void setListaNotas(Double listaNotas){
        this.listaNotas = listaNotas;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma){
        this.turma = turma;
    }

}





