package on.fiap.ride.veiculos;

import on.fiap.ride.model.veiculos;

public class principal {
    public static void main(String[] args) {
        veiculos cadastro = new veiculos();

        cadastro.setCadastro("Carlos", "ABC-1234", 200, "Branco", "Fiat Up");

        cadastro.adiconarGasolina(40);
        cadastro.gasolinaGasta(50);

        cadastro.infosDoUsuario();
    }
}
