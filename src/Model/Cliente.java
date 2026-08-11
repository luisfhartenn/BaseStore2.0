package Model;

public class Cliente extends Pessoa {
    public String cpf;

    public Cliente(int idPessoa, String nomePessoa, String enderecoPessoa, String emailPessoa, String telefonePessoa, String cpf) {
        super(idPessoa, nomePessoa, enderecoPessoa, emailPessoa, telefonePessoa);
        this.cpf = cpf;
    }
    
    public void cadastrarCliente(int idPessoa, String nomePessoa, String cpf, String emailPessoa, String enderecoPessoa, String telefonePessoa) {
        super.cadastrarPessoa(idPessoa, nomePessoa, enderecoPessoa, emailPessoa, telefonePessoa);
        this.cpf = cpf;
    }
    
    @Override
    public void exibirDocumento() {
        System.out.println("CPF: " + cpf);
    }
}
