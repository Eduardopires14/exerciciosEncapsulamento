package AvaliacaoFilme;

import java.util.ArrayList;
import java.util.List;

public class Filme {
    private String nome;
    private List<Double> avaliacoes;


    public Filme(String nome) {
        this.nome = nome;
        this.avaliacoes = new ArrayList<>();
    }

    public void adicionarAvaliacao (double nota){
        avaliacoes.add(nota);
    }

    public void calculoMedia () {
        double totalNotas = 0;
        double media;

        for (Double avaliacao : avaliacoes) {
            totalNotas += avaliacao;
        }

        media = totalNotas/ (double) avaliacoes.size();
        System.out.printf("Média de avaliações para %s: %.2f ", getNome(), media);

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
