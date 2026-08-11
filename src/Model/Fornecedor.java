package Model;

public class Fornecedor extends Pessoa {
    public String cnpj;

    public Fornecedor() {
        super();
    }
         
    public void cadastrarFornecedor(int idPessoa, String nomePessoa, String enderecoPessoa, String emailPessoa, String telefonePessoa, String cnpj) {
        super.cadastrarPessoa(idPessoa, nomePessoa, enderecoPessoa, emailPessoa, telefonePessoa);
        this.cnpj = cnpj;
    }

    public void setFornecedor(int idPessoa, String nomePessoa, String enderecoPessoa, String emailPessoa, String telefonePessoa, String cnpj) {
        super.setPessoa(idPessoa, nomePessoa, enderecoPessoa, emailPessoa, telefonePessoa);
        this.cnpj = cnpj;
    }
          
    @Override
    public void exibirDocumento() {
        System.out.println("CNPJ: " + cnpj);
    }
}