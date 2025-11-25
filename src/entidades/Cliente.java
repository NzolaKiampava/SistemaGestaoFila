/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.io.Serializable;

/**
 * Classe que representa um cliente no supermercado
 * @author Nzola Kiampava
 */
public class Cliente implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int contadorId = 1;
    
    private int id;
    private int numeroProdutos;
    
    /**
     * Construtor que cria um cliente com quantidade aleatória de produtos (2-120)
     */
    public Cliente() {
        this.id = contadorId++;
        this.numeroProdutos = gerarNumeroProdutosAleatorio();
    }
    
    /**
     * Gera um número aleatório de produtos entre 2 e 120
     */
    private int gerarNumeroProdutosAleatorio() {
        return 2 + (int)(Math.random() * 119);
    }
    
    public int getId() {
        return id;
    }
    
    public int getNumeroProdutos() {
        return numeroProdutos;
    }
    
    public static void setContadorId(int novoContador) {
        contadorId = novoContador;
    }
    
    public static int getContadorId() {
        return contadorId;
    }
    
    @Override
    public String toString() {
        return "C" + id + "(" + numeroProdutos + "p)";
    }
}
