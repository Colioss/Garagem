public class Garagem {
    public static void main(String[] args) {

        Carro meuCarro = new Carro( "Toyota", "Corolla", 4);
        Motocicleta minhaMoto = new Motocicleta ("Honda", "CB 500", 500);

        System.out.println("Ações com o carro");
        meuCarro.ligar(); //Método herdado de veículo
        meuCarro.abrirPortaMala(); //Método especifico de Carro
        meuCarro.desligar(); //Método herdado de Veículo

        System.out.println("\n Ações com a Motocicleta");
        minhaMoto.ligar(); //Método herdado de veículo
        minhaMoto.empinar(); //Método específico de motocicleta
        minhaMoto.desligar(); //Método herdado de Veículo

    }
}