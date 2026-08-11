/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Luiz
 */
public class Produto {
    public int idProduto;
    public String nomeProduto;
    public double preco;
    Fornecedor fornecedor;
    
    public void cadastrarProduto(int idProduto, String nomeProduto, double preco)
    {
         //Desenvolver código
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.preco = preco;
    }
    

    
}
