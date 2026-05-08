package br.edu.instituicao.service;

import java.util.ArrayList;
import br.edu.instituicao.interfaces.Avaliavel;

public class RelatorioAcademico  {

    private ArrayList<Avaliavel>dados;

    public RelatorioAcademico() {
        dados = new ArrayList<>();
    }

    public void adicionarDados(Avaliavel objeto)  {
        dados.add(objeto);
    }

    public double calcularMediaGeral() {

        if (dados.isEmpty()) {
            return 0;
        }

        double soma = 0;

        for (Avaliavel a : dados ) {
            soma += a.getMediaFinal( );
        }

        return soma / dados.size( );
    }
}