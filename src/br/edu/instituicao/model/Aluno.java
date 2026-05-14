package br.edu.instituicao.model;

import java.util.ArrayList;

import br.edu.instituicao.interfaces.Avaliavel;

public class Aluno extends Pessoa implements Avaliavel {

    private String matricula;
    private ArrayList<Double> notas;

    public Aluno(String nome,
                 String cpf,
                 String email,
                 String matricula) {

        super(nome, cpf, email);

        this.matricula = matricula;

        notas = new ArrayList<>();
    }

    public void adicionarNota(double nota) {

        notas.add(nota);
    }

    @Override
    public double getMediaFinal() {

        if(notas.isEmpty()) {

            return 0;
        }

        double soma = 0;

        for(Double nota : notas) {

            soma += nota;
        }

        return soma / notas.size();
    }

    public String getMatricula() {

        return matricula;
    }

    public ArrayList<Double> getNotas() {

        return notas;
    }
}
