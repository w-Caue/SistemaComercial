package models;

public class ClientePJ extends Cliente{
    private String cnpj;

    public ClientePJ(){

    }

    public ClientePJ(String nome, String endereco, String email, String cnpj) {
        super(nome, endereco, email);
        this.cnpj = cnpj;
    }

    @Override
    public String toString() {
        return "Nome: " + super.getNome() + " Endereço: " + super.getEmail() + " Email: " + super.getEmail() + " Cnpj: " + cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}
