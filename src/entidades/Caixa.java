/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Classe que representa uma caixa de atendimento do supermercado
 * @author Nzola Kiampava
 */
public class Caixa implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int contadorId = 1;
    
    private int id;
    private Queue<Cliente> fila;
    private int clientesAtendidos;
    private int tempoTotalAtendimento;
    private int tempoRestanteClienteAtual;
    private int tempoAtendimentoPorProduto;
    
    /**
     * Construtor da caixa
     * @param tempoAtendimentoPorProduto Tempo em segundos para atender cada produto
     */
    public Caixa(int tempoAtendimentoPorProduto) {
        this.id = contadorId++;
        this.fila = new LinkedList<>();
        this.clientesAtendidos = 0;
        this.tempoTotalAtendimento = 0;
        this.tempoRestanteClienteAtual = 0;
        this.tempoAtendimentoPorProduto = tempoAtendimentoPorProduto;
    }
    
    /**
     * Adiciona um cliente à fila
     */
    public void adicionarCliente(Cliente cliente) {
        fila.add(cliente);
        
        // Se for o primeiro da fila, calcula o tempo de atendimento
        if (fila.size() == 1) {
            tempoRestanteClienteAtual = cliente.getNumeroProdutos() * tempoAtendimentoPorProduto;
        }
    }
    
    /**
     * Atende durante T segundos
     * @param tempoAtendimento Tempo de atendimento em segundos
     * @return Tempo restante caso seja maior que o necessário
     */
    public int atender(int tempoAtendimento) {
        if (fila.isEmpty()) {
            return 0;
        }
        
        if (tempoAtendimento < tempoRestanteClienteAtual) {
            // T é inferior ao tempo necessário
            tempoRestanteClienteAtual -= tempoAtendimento;
            tempoTotalAtendimento += tempoAtendimento;
            return 0;
            
        } else if (tempoAtendimento == tempoRestanteClienteAtual) {
            // T é igual ao tempo necessário
            finalizarAtendimentoClienteAtual();
            return 0;
            
        } else {
            // T é superior ao tempo necessário
            int tempoSobrando = tempoAtendimento - tempoRestanteClienteAtual;
            finalizarAtendimentoClienteAtual();
            
            // Recursão para atender o próximo cliente com o tempo restante
            if (!fila.isEmpty()) {
                return atender(tempoSobrando);
            }
            return 0;
        }
    }
    
    /**
     * Finaliza o atendimento do cliente atual
     */
    private void finalizarAtendimentoClienteAtual() {
        tempoTotalAtendimento += tempoRestanteClienteAtual;
        fila.poll(); // Remove o cliente do topo
        clientesAtendidos++;
        
        // Atualiza o tempo para o próximo cliente
        if (!fila.isEmpty()) {
            Cliente proximoCliente = fila.peek();
            tempoRestanteClienteAtual = proximoCliente.getNumeroProdutos() * tempoAtendimentoPorProduto;
        } else {
            tempoRestanteClienteAtual = 0;
        }
    }
    
    /**
     * Calcula o tempo médio de atendimento por cliente
     */
    public double getTempoMedioAtendimento() {
        if (clientesAtendidos == 0) {
            return 0.0;
        }
        return (double) tempoTotalAtendimento / clientesAtendidos;
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public int getNumeroClientesEmFila() {
        return fila.size();
    }
    
    public int getClientesAtendidos() {
        return clientesAtendidos;
    }
    
    public int getTempoTotalAtendimento() {
        return tempoTotalAtendimento;
    }
    
    public int getTempoRestanteClienteAtual() {
        return tempoRestanteClienteAtual;
    }
    
    public Queue<Cliente> getFila() {
        return fila;
    }
    
    public static void setContadorId(int novoContador) {
        contadorId = novoContador;
    }
    
    public static int getContadorId() {
        return contadorId;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Caixa ").append(id)
          .append(" | Clientes em fila: ").append(fila.size())
          .append(" | Atendidos: ").append(clientesAtendidos)
          .append(" | Tempo total: ").append(tempoTotalAtendimento).append("s")
          .append(" | Tempo médio: ").append(String.format("%.2f", getTempoMedioAtendimento())).append("s")
          .append(" | Tempo restante cliente atual: ").append(tempoRestanteClienteAtual).append("s");
        
        return sb.toString();
    }
}
