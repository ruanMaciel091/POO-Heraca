package Ex01;

public class Pessoa {
    private String nome;
    private String endereco;
    private String telefone;

    Pessoa(String nome, String endereco, String telefone) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public String getPessoa(){
        return "Nome: "+nome+"\nEndereço: "+endereco+"\nTelefone:  "+telefone;
    }
}
