package br.edu.instituicao.service;

import java.util.ArrayList;

import br.edu.instituicao.model.Aluno;
import br.edu.instituicao.model.Pessoa;

/**
 * [PADRAO]
 * Implementação do padrão Singleton.
 */
public class Secretaria {

    private static Secretaria instancia;

    private ArrayList<Pessoa> pessoas;

    private Secretaria() {

        pessoas = new ArrayList<>();
    }

    public static Secretaria getInstance() {

        if(instancia == null) {

            instancia = new Secretaria();
        }

        return instancia;
    }

    public void cadastrarPessoa(Pessoa pessoa) {

        pessoas.add(pessoa);
    }

    public void listarPessoas() {

        for(Pessoa p : pessoas) {

            System.out.println("----------------");
            System.out.println("Nome: " + p.getNome());
            System.out.println("Email: " + p.getEmail());
        }
    }

    public Aluno buscarAluno(String matricula) {

        for(Pessoa p : pessoas) {

            if(p instanceof Aluno) {

                Aluno aluno = (Aluno) p;

                if(aluno.getMatricula()
                        .equals(matricula)) {

                    return aluno;
                }
            }
        }

        return null;
    }

    public ArrayList<Pessoa> getPessoas() {

        return pessoas;
    }
}