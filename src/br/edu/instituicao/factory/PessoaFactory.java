package br.edu.instituicao.factory;

import br.edu.instituicao.model.Aluno;
import br.edu.instituicao.model.Coordenador;
import br.edu.instituicao.model.Pessoa;
import br.edu.instituicao.model.Professor;

/**
 * [PADRAO]
 * Implementação do padrão Factory Method.
 */
public class PessoaFactory {

    public static Pessoa criarPessoa(
            String tipo,
            String nome,
            String cpf,
            String email,
            String codigo,
            String senha
    ) {

        if(tipo.equalsIgnoreCase("ALUNO")) {

            return new Aluno(
                    nome,
                    cpf,
                    email,
                    codigo
            );
        }

        else if(tipo.equalsIgnoreCase("PROFESSOR")) {

            return new Professor(
                    nome,
                    cpf,
                    email,
                    codigo,
                    senha
            );
        }

        else if(tipo.equalsIgnoreCase("COORDENADOR")) {

            return new Coordenador(
                    nome,
                    cpf,
                    email,
                    codigo,
                    senha
            );
        }

        return null;
    }
}