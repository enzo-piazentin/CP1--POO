package on.fiap.ride.model;

public class veiculos {
    //Aqui está criando as variavies
    private String dono, placa, cor, modelo;
    private double gasolina;

    //Aqui faz recebe as informações do Usuario
    public void setCadastro(String dono, String placa, double gasolina, String cor, String modelo){
        this.dono = dono;
        this.placa = placa;
        this.gasolina = gasolina;
        this.cor = cor;
        this.modelo = modelo;
    }
    //Aqui retorna a informação cor
    public String getCor() {
        return cor;
    }

    //Aqui retorna a informação Modelo
    public String getModelo() {
        return modelo;
    }

    //Aqui retorna o nome do Dono
    public String getDono() {
        return dono;
    }

    //Aqui retorna a informação Placa
    public String getPlaca() {
        return placa;
    }

    //Aqui retorna a informação da gasolina, se for menor que 0 vai retornar 0
    public double getGasolina() {
        if (gasolina >= 0)
            return gasolina;
        else {
            return gasolina = 0;
        }
    }

    //Aqui adiciona Gasolina e se adicionar menor que 0 vai mostrar erro
    public void adiconarGasolina(double adicionar){
        if (adicionar >= 0) {
            gasolina += adicionar;
            System.out.println("Foi adicionado: "+ adicionar);
            System.out.println("Gasolina: " + getGasolina());
        }else {
            System.out.println("Erro: Valor tem que ser positivo");
        }
    }

    //Aqui mostra o valor da gasolina gasta e não pode ser menor que 0 se não da erro
    public void gasolinaGasta(double gasto) {
        if (gasto >= 0 ){
            gasolina -= gasto;
            System.out.println("Foi gasto: " + getGasolina());
        }else {
            System.out.println("Erro: Valor tem que ser positivo");
        }
    }

    //Mostra as Informações do Usuario
    public void infosDoUsuario(){
        System.out.println("Dono: " + getDono() + " | Placa: " + getPlaca() + " | Modelo: "+ getModelo()+" | Cor: "+ getCor() + " | Gasolina: " + getGasolina());
    }
}
