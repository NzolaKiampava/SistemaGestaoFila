/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Classe responsável por gerir as caixas e operações do supermercado
 * @author Nzola Kiampava
 */
public class GestorFilas implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String ARQUIVO_DADOS = "dados_supermercado.dat";
    
    private List<Caixa> caixas;
    private int tempoAtendimentoPorProduto;
    
    public GestorFilas(int numeroCaixas, int tempoAtendimentoPorProduto) {
        this.caixas = new ArrayList<>();
        this.tempoAtendimentoPorProduto = tempoAtendimentoPorProduto;
        
        for (int i = 0; i < numeroCaixas; i++) {
            caixas.add(new Caixa(tempoAtendimentoPorProduto));
        }
    }
    
    /**
     * Mostra as filas de todas as caixas em formato texto
     */
    public void mostrarFilas() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("ESTADO DAS CAIXAS DO SUPERMERCADO");
        System.out.println("=".repeat(80));
        
        for (Caixa caixa : caixas) {
            System.out.println(caixa);
            
            // Mostra a fila visualmente
            if (caixa.getNumeroClientesEmFila() > 0) {
                System.out.print("  Fila: ");
                for (Cliente cliente : caixa.getFila()) {
                    System.out.print("[" + cliente + "] ");
                }
                System.out.println();
            } else {
                System.out.println("  Fila: VAZIA");
            }
            System.out.println("-".repeat(80));
        }
        System.out.println();
    }
    
    /**
     * Cria um novo cliente e o adiciona à caixa com menor fila
     */
    public void criarCliente() {
        Cliente novoCliente = new Cliente();
        Caixa caixaMenorFila = encontrarCaixaMenorFila();
        
        caixaMenorFila.adicionarCliente(novoCliente);
        
        System.out.println("Cliente " + novoCliente.getId() + 
                          " criado com " + novoCliente.getNumeroProdutos() + 
                          " produtos e adicionado à Caixa " + caixaMenorFila.getId());
    }
    
    /**
     * Encontra a caixa com menor número de clientes em fila
     */
    private Caixa encontrarCaixaMenorFila() {
        Caixa menorFila = caixas.get(0);
        
        for (Caixa caixa : caixas) {
            if (caixa.getNumeroClientesEmFila() < menorFila.getNumeroClientesEmFila()) {
                menorFila = caixa;
            }
        }
        
        return menorFila;
    }
    
    /**
     * Adiciona uma nova caixa de atendimento
     */
    public void adicionarCaixa() {
        Caixa novaCaixa = new Caixa(tempoAtendimentoPorProduto);
        caixas.add(novaCaixa);
        System.out.println("Nova caixa " + novaCaixa.getId() + " adicionada com sucesso!");
    }
    
    /**
     * Remove caixas sem clientes em fila
     */
    public void retirarCaixasVazias() {
        int caixasRemovidas = 0;
        Iterator<Caixa> iterator = caixas.iterator();
        
        while (iterator.hasNext()) {
            Caixa caixa = iterator.next();
            if (caixa.getNumeroClientesEmFila() == 0) {
                iterator.remove();
                caixasRemovidas++;
            }
        }
        
        if (caixasRemovidas > 0) {
            System.out.println(caixasRemovidas + " caixa(s) vazia(s) removida(s).");
        } else {
            System.out.println("Nenhuma caixa vazia para remover.");
        }
    }
    
    /**
     * Atende T segundos em todas as caixas
     */
    public void atenderTempo(int tempo) {
        System.out.println("\nAtendendo " + tempo + " segundos...");
        
        for (Caixa caixa : caixas) {
            caixa.atender(tempo);
        }
        
        System.out.println("Atendimento de " + tempo + " segundos concluído!");
    }
    
    /**
     * Salva os dados em arquivo
     */
    public void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_DADOS))) {
            oos.writeObject(this);
            oos.writeInt(Cliente.getContadorId());
            oos.writeInt(Caixa.getContadorId());
            System.out.println("Dados salvos com sucesso!");
        } catch (IOException e) {
            System.err.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
    
    /**
     * Carrega os dados do arquivo
     */
    public static GestorFilas carregarDados() {
        File arquivo = new File(ARQUIVO_DADOS);
        
        if (!arquivo.exists()) {
            return null;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO_DADOS))) {
            GestorFilas gestor = (GestorFilas) ois.readObject();
            Cliente.setContadorId(ois.readInt());
            Caixa.setContadorId(ois.readInt());
            System.out.println("Dados carregados com sucesso!");
            return gestor;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar dados: " + e.getMessage());
            return null;
        }
    }
    
    public int getNumeroCaixas() {
        return caixas.size();
    }
    
    public int getTempoAtendimentoPorProduto() {
        return tempoAtendimentoPorProduto;
    }
}
