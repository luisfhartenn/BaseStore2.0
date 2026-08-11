/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.List;

public class BancoSimulado {
    // Listas estáticas para guardar os cadastros em memória enquanto o programa roda
    public static List<Produto> produtos = new ArrayList<>();
    public static List<Cliente> clientes = new ArrayList<>();
    public static List<Fornecedor> fornecedores = new ArrayList<>();
    public static List<Venda> vendas = new ArrayList<>();
}