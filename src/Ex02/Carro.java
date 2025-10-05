package Ex02;

public class Carro extends Veiculo {
    // Atributo específico do Carro
    private int quantidadePortas;


    public Carro(String marca, String modelo, int quantidadePortas) {
        super(marca, modelo);
        this.quantidadePortas = quantidadePortas;
    }

    public void exibirInfo() {
        super.exibirInfo();
        System.out.println(", Portas: " + this.quantidadePortas);
    }
}
