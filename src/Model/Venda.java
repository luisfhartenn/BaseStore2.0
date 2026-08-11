/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Venda {
    public int idVenda;
    public LocalDate dataVenda;
    public double valorTotal;
    
    public List<Produto> produtosVendidos; 
    
    public void cadastrarVenda(int idVenda, LocalDate dataVenda) {
        this.idVenda = idVenda;
        this.dataVenda = dataVenda;
        this.valorTotal = 0.0;
        this.produtosVendidos = new ArrayList<>(); 
    }

    public void adicionarProduto(Produto produto) {
        produtosVendidos.add(produto);
        System.out.println("Item adicionado: " + produto.nomeProduto);
    }
          
    public void calcularValorTotal() {
        this.valorTotal = 0.0;
        
        for (Produto p : produtosVendidos) {
            this.valorTotal += p.preco;
        }
    }
    
    public void visualizarVenda() {
        System.out.println("\n=== Resumo da Venda ===");
        System.out.println("ID: " + idVenda);
        System.out.println("Data: " + dataVenda);
        System.out.println("Itens Comprados:");
        
        for (Produto p : produtosVendidos) {
            System.out.println("- " + p.nomeProduto + " (R$ " + p.preco + ")");
        }
        
        System.out.println("VALOR TOTAL: R$ " + valorTotal);
        System.out.println("=======================\n");
    }
}