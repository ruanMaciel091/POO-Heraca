package Ex01;

public class TesteFornecedor {
    public static void main(String[] args) {
        Fornecedor f1 = new Fornecedor(
                "Novo Mundo",
                "BR 316, N° 1232",
                "11-2323-2323",
                10000,
                4000);

        System.out.println(f1.getPessoa());
        System.out.println(f1.getSaldo());

    }
}
