package Ex01;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("", "", "");
        Pessoa p2 = new Pessoa("ruan", "rua velha", "9999-9999");
        Pessoa p3 = new Pessoa("samaraaaa", "rua nova", "1111-1111");




        System.out.printf(p1.getPessoa(),"\n");
        System.out.printf(p2.getPessoa(),"\n");
        System.out.printf(p3.getPessoa(),"\n");

    }
}
