public class Carro extends Veiculo {

    //Carro é um veículo, herdando marca, modelo, ligar() e desligar()

    private int numeroDePortas;

    public Carro(String marca, String modelo, int numeroDePortas) {
        //Chamando o construtor de veículo para inicializar marca e modelo
        super(marca, modelo);
        this.numeroDePortas = numeroDePortas;
    }

    public void abrirPortaMala() {
        System.out.println("O porta-malas do " + modelo + " foi aberto.");
    }

}
