package Model;

public abstract class Pessoa {
    public int idPessoa;
    public String nomePessoa;
    public String enderecoPessoa;
    public String emailPessoa;
    public String telefonePessoa; 

    // Construtor vazio (necessário para a herança funcionar de forma flexível)
    public Pessoa() {}

    public Pessoa(int idPessoa, String nomePessoa, String enderecoPessoa, String emailPessoa, String telefonePessoa) {
        this.idPessoa = idPessoa;
        this.nomePessoa = nomePessoa;
        this.enderecoPessoa = enderecoPessoa;
        this.emailPessoa = emailPessoa;
        this.telefonePessoa = telefonePessoa;
    }

    // Declaração do método abstrato para as classes filhas sobrescreverem
    public abstract void exibirDocumento();

    public void cadastrarPessoa(int idPessoa, String nomePessoa, String enderecoPessoa, String emailPessoa, String telefonePessoa) {
        this.idPessoa = idPessoa;
        this.nomePessoa = nomePessoa;
        this.enderecoPessoa = enderecoPessoa;
        this.emailPessoa = emailPessoa;
        this.telefonePessoa = telefonePessoa;
    }

    public void setPessoa(int idPessoa, String nomePessoa, String enderecoPessoa, String emailPessoa, String telefonePessoa) {
        this.idPessoa = idPessoa;
        this.nomePessoa = nomePessoa;
        this.enderecoPessoa = enderecoPessoa;
        this.telefonePessoa = telefonePessoa;
    }

    public String getNome() { return nomePessoa; }
    public String getEndereco() { return enderecoPessoa; }
    public String getEmail() { return emailPessoa; }
    public String getTelefone() { return telefonePessoa; }
}