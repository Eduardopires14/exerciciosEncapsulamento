package AvaliacaoFilme;

public class AppFilme {
    public static void main(String[] args) {

        Filme matrix = new Filme("Matrix");
        matrix.adicionarAvaliacao(5.2);
        matrix.adicionarAvaliacao(4.8);
        matrix.adicionarAvaliacao(5.6);
        matrix.adicionarAvaliacao(3.8);
        matrix.adicionarAvaliacao(4.4);

        matrix.calculoMedia();

    }
}
