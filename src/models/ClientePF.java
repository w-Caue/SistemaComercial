package models;

public class ClientePF extends Cliente{
    private String cpf;

    public ClientePF(){

    }

    public ClientePF(String nome, String endereco, String email, String cpf) {
        super(nome, endereco, email);
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Nome: " + super.getNome() + " Endereço: " + super.getEmail() + " Email: " + super.getEmail() + " Cpf: " + cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
