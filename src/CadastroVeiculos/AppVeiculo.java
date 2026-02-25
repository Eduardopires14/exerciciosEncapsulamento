package CadastroVeiculos;

import java.util.ArrayList;
import java.util.List;

public class AppVeiculo {
    public static void main(String[] args) {

        Veiculo veiculo = new Veiculo("Uno", "IWF9D66", 2012);
        Veiculo veiculo1 = new Veiculo("Palio", "ISV4745", 2015);

        List<Veiculo> listaDeVeiculos = new ArrayList<Veiculo>();
        listaDeVeiculos.add(veiculo);
        listaDeVeiculos.add(veiculo1);

        System.out.println(veiculo);
        System.out.println(veiculo1);

        System.out.println(listaDeVeiculos);

    }
}
