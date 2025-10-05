package Ex02;

public class Garagem {
    public static void main(String[] args) {
        Veiculo[] minhaGaragem = new Veiculo[4];

        minhaGaragem[0] = new Carro("Ford", "Ka", 4);
        minhaGaragem[1] = new Moto("Honda", "CB 500", 500);
        minhaGaragem[2] = new Carro("Chevrolet", "Onix", 4);
        minhaGaragem[3] = new Moto("Yamaha", "Lander", 250);

        for (Veiculo veiculoDaVez : minhaGaragem) {
            veiculoDaVez.exibirInfo();
        }
    }
}
