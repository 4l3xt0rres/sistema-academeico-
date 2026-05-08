package br.edu.instituicao.service;

import java.util.ArrayList;

import br.edu.instituicao.model.Aluno;
import br.edu.instituicao.model.Pessoa;

public class Secretaria {

    private ArrayList<Pessoa> pessoas;

    public Secretaria() {
        pessoas = new ArrayList<>( );
    }

    public void cadastrarPessoa(Pessoa pessoa)  {
        pessoas.add(pessoa);
    }

    public void listarPessoas() {

        for (Pessoa p : pessoas) {

            System.out.println("Nome: " + p.getNome());
            System.out.println("Email: " + p.getEmail());

            System.out.println("----------------" );
        }
    }

    public Aluno buscarAluno(String matricula ) {

        for (Pessoa p : pessoas) {

            if (p instanceof Aluno) {

                Aluno aluno = (Aluno) p;

                if (aluno.getMatricula().equals(matricula) ) {
                    return aluno;
                }
            }
        }

        return null;
    }

    public ArrayList<Pessoa> getPessoas() {
        return pessoas;
    }}