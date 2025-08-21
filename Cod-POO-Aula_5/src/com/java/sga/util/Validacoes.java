package com.java.sga.util;

public class Validacoes {
    // Construtor privado para evitar instanciação
    private Validacoes() {

    }

    // Validação básica para nome (não pode ser nulo ou vazio)

    public static String validarNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            return nome;
            // valido
        } else {
            System.out.println("sem nome (nulo ou vazio)");
            // não valido
        }

        return nome;
    }

    // Validação para matrícula (não pode ser nula ou vazia)

    public static String validarMatricula(String matricula) {
        if (matricula != null && !matricula.isEmpty()) {
            return matricula;
            // valido
        } else {
            System.out.println("sem matricula (nula ou vazia)");
            // não valido
        }

        return matricula;
    }

    // Validação para disciplina (não pode ser nula ou vazia)

    public static String validarDisciplina(String disciplina) {
        if (disciplina != null && !disciplina.isEmpty()) {
            return disciplina;
            // valido
        } else {
            System.out.println("sem disciplina (nula ou vazia)");
            // não valido
        }

        return disciplina;
    }

    // Validação para turma (não pode ser nula ou vazia)

    public static String validarTurma(String turma) {
        if (turma != null && !turma.isEmpty()) {
            return turma;
            // valido
        } else {
            System.out.println("sem turma (nula ou vazia)");
            // não valido
        }

        return turma;
    }

    // Validação para notas (deve estar entre 0 e 10)

    public static Float validarListaNotas(Float listaNotas) {
        if (listaNotas <= 0 && listaNotas >= 10) {
            return listaNotas;
            // valido
        } else {
            System.out.printf("Nota menor que 0 ou maior que 10");
            // não valido
        }
        return listaNotas;

        
    }

    // Validação para objetos não nulos (genérica)

    public static <T> T Objeto(T objeto, String mensagemErro) {
        if (objeto == null) {
            throw new IllegalArgumentException(mensagemErro);
        }
        return objeto;
    }
}
    


