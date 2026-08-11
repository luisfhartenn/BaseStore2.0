package Model;

import java.time.LocalDate;

public class BaseStore {

    public static void main(String[] args) {
       
        Fornecedor f1 = new Fornecedor();
        
        f1.cadastrarFornecedor(1, "Growth", "rua tal", "growth@gmail.com", "(81)98710-9988", "01.001.001/0001-00");
        f1.exibirDocumento();
        
        // 1. Criando os produtos da loja
        Produto whey = new Produto();
        whey.cadastrarProduto(1, "Whey Protein Concentrado", 120.50);
        
        Produto creatina = new Produto();
        creatina.cadastrarProduto(2, "Creatina Pura 300g", 85.90);
        
        // 2. Iniciando uma nova Venda
        Venda venda1 = new Venda();
        venda1.cadastrarVenda(101, LocalDate.now());
        
        // 3. Adicionando os produtos no carrinho (lista) da venda
        venda1.adicionarProduto(whey);
        venda1.adicionarProduto(creatina);
        
        // 4. Calculando e exibindo o resultado
        venda1.calcularValorTotal();
        venda1.visualizarVenda();
        
        
    }
}