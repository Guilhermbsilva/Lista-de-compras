package com.java.sga.app;

import com.java.sga.model.Aluno;
import com.java.sga.model.Professor;
import com.java.sga.util.Validacoes;

public class Teste {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Gestão Acadêmica - Teste Inicial ===\n");
        
        // Testando validações
        testarValidacoes();
        
        // Testando modelos
        testarModelos();
    }
    
    private static void testarValidacoes() {
        System.out.println("--- Testando Validações ---");
        
        // Testando validação de nome
        System.out.println("Teste de nome válido: " + Validacoes.validarNome("João Silva"));
        System.out.println("Teste de nome inválido (null): " + Validacoes.validarNome(null));
        System.out.println("Teste de nome inválido (vazio): " + Validacoes.validarNome(""));
        
        // Testando validação de matrícula
        System.out.println("Teste de matrícula válida: " + Validacoes.validarMatricula("2023001"));
        System.out.println("Teste de matrícula inválida (null): " + Validacoes.validarMatricula(null));
        
        // Testando validação de disciplina
        System.out.println("Teste de disciplina válida: " + Validacoes.validarDisciplina("Programação Orientada a Objetos"));
        System.out.println("Teste de disciplina inválida (vazia): " + Validacoes.validarDisciplina("   "));
        
        // Testando validação de turma
        System.out.println("Teste de turma válida: " + Validacoes.validarTurma("Turma A"));
        System.out.println("Teste de turma inválida (null): " + Validacoes.validarTurma(null));
        
        // Testando validação de nota
        // A letra f serve para que os numeros sejam interpretados como float
        System.out.println("Teste de nota válida (8.5): " + Validacoes.validarListaNotas(8.5f));
        System.out.println("Teste de nota inválida (-1): " + Validacoes.validarListaNotas(-1f));
        System.out.println("Teste de nota inválida (11): " + Validacoes.validarListaNotas(11f));
        
        // Testando validação de objeto
        System.out.println("Teste de objeto válido: " + Validacoes.Objeto(null, "Teste"));
        System.out.println("Teste de objeto inválido (null): " + Validacoes.Objeto(null, null));
        
        System.out.println();
    }
    
    private static void testarModelos() {
        System.out.println("--- Testando Modelos ---");
        
        // Criando e testando Aluno
        System.out.println("Criando aluno...");
        Aluno aluno1 = new Aluno("Maria Santos", "2023001");
        System.out.println("Aluno criado: " + aluno1);
        
        // Testando getters e setters do aluno
        System.out.println("Nome do aluno: " + aluno1.getNome());
        System.out.println("Matrícula do aluno: " + aluno1.getMatricula());
        System.out.println("Notas do aluno: " + aluno1.getListaNotas());
        System.out.println("Turma do aluno: " + aluno1.getTurma());
        
        // Modificando dados do aluno
        aluno1.setNome("Maria Silva Santos");
        aluno1.setListaNotas(8.5);
        System.out.println("Aluno após modificação: " + aluno1);
        
        // Criando e testando Professor
        System.out.println("\nCriando professor...");
        Professor professor1 = new Professor("Dr. Carlos Oliveira", "PROF001");
        System.out.println("Professor criado: " + professor1);
        
        // Testando getters e setters do professor
        System.out.println("Nome do professor: " + professor1.getNome());
        System.out.println("Matrícula do professor: " + professor1.getMatricula());
        System.out.println("Disciplina do professor: " + professor1.getDisciplina());
        System.out.println("Turmas do professor: " + professor1.getListaTurmas());
        
        // Modificando dados do professor
        professor1.setDisciplina("POO Avançado");
        professor1.setListaTurmas("Turma A, Turma B, Turma C");
        System.out.println("Professor após modificação: " + professor1);
        
        // Testando equals e hashCode
        System.out.println("\nTestando equals e hashCode...");
        Aluno aluno2 = new Aluno("Maria Silva Santos", "2023001");
        System.out.println("Aluno1 equals Aluno2: " + aluno1.equals(aluno2));
        System.out.println("HashCode Aluno1: " + aluno1.hashCode());
        System.out.println("HashCode Aluno2: " + aluno2.hashCode());
        
        Professor professor2 = new Professor("Dr. Carlos Oliveira", "PROF001");
        System.out.println("Professor1 equals Professor2: " + professor1.equals(professor2));
        System.out.println("HashCode Professor1: " + professor1.hashCode());
        System.out.println("HashCode Professor2: " + professor2.hashCode());
        
        System.out.println("\n=== Testes concluídos com sucesso! ===");
    }
}
