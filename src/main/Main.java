/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import entidades.GestorFilas;
import java.util.Scanner;

/**
 *
 * @author User02
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static GestorFilas gestor;
    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("    SISTEMA DE GESTÃO DE FILAS DE SUPERMERCADO             ║");
        System.out.println("==================================================");
        
        // Tentar carregar dados existentes
        gestor = GestorFilas.carregarDados();
        
        if (gestor == null) {
            System.out.println("\nNenhum dado anterior encontrado. Iniciando nova simulação.");
            inicializarSimulacao();
        } else {
            System.out.println("\nDados anteriores carregados.");
            System.out.print("Deseja continuar com os dados anteriores? (S/N): ");
            String resposta = scanner.nextLine().trim().toUpperCase();
            
            if (!resposta.equals("S")) {
                inicializarSimulacao();
            }
        }
        
        // Escolher modo de funcionamento
        escolherModo();
        
        // Salvar dados ao finalizar
        gestor.salvarDados();
        System.out.println("\nPrograma encerrado. Até breve!");
    }
    
    /**
     * Inicializa uma nova simulação com parâmetros do usuário
     */
    private static void inicializarSimulacao() {
        System.out.println("\n--- CONFIGURAÇÃO INICIAL ---");
        
        int tempoAtendimento = lerInteiro(
            "Tempo de atendimento por produto (segundos) [padrão: 5]: ",
            5
        );
        
        int numeroCaixas = lerInteiro(
            "Número de caixas no início [padrão: 4]: ",
            4
        );
        
        gestor = new GestorFilas(numeroCaixas, tempoAtendimento);
        System.out.println("Simulação configurada com sucesso!");
    }
    
    /**
     * Permite escolher o modo de funcionamento
     */
    private static void escolherModo() {
        System.out.println("\n--- ESCOLHA O MODO DE FUNCIONAMENTO ---");
        System.out.println("1. Modo Manual");
        System.out.println("2. Modo Automático");
        System.out.print("Escolha uma opção: ");
        
        int opcao = lerInteiro("", 1);
        
        if (opcao == 1) {
            modoManual();
        } else if (opcao == 2) {
            modoAutomatico();
        } else {
            System.out.println("Opção inválida. Iniciando modo manual.");
            modoManual();
        }
    }
    
    /**
     * Executa o modo manual
     */
    private static void modoManual() {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n==========================================================");
            System.out.println("                       MODO MANUAL                          ");
            System.out.println("____________________________________________________________");
            System.out.println(" 1. Mostrar filas das caixas                                ");
            System.out.println(" 2. Criar cliente                                           ");
            System.out.println(" 3. Adicionar caixa                                         ");
            System.out.println(" 4. Retirar caixas vazias                                   ");
            System.out.println(" 5. Atender T tempo                                         ");
            System.out.println(" 0. Sair e salvar                                           ");
            System.out.println("____________________________________________________________");
            System.out.print("Escolha uma opção: ");
            
            int opcao = lerInteiro("", 0);
            
            switch (opcao) {
                case 1:
                    gestor.mostrarFilas();
                    break;
                case 2:
                    gestor.criarCliente();
                    break;
                case 3:
                    gestor.adicionarCaixa();
                    break;
                case 4:
                    gestor.retirarCaixasVazias();
                    break;
                case 5:
                    System.out.print("Digite o tempo de atendimento (segundos): ");
                    int tempo = lerInteiro("", 1);
                    gestor.atenderTempo(tempo);
                    break;
                case 0:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    /**
     * Executa o modo automático
     */
    private static void modoAutomatico() {
        System.out.println("\n--- CONFIGURAÇÃO MODO AUTOMÁTICO ---");
        
        int intervaloMaximo = lerInteiro(
            "Intervalo de tempo máximo entre clientes (segundos) [padrão: 15]: ",
            15
        );
        
        System.out.println("\nModo automático iniciado!");
        System.out.println("Pressione ENTER para avançar ou digite 'SAIR' para terminar.");
        
        boolean continuar = true;
        int ciclo = 1;
        
        while (continuar) {
            System.out.println("\n" + "═".repeat(60));
            System.out.println("CICLO " + ciclo);
            System.out.println("═".repeat(60));
            
            // 1. Mostra as filas
            gestor.mostrarFilas();
            
            // 2. Gera número aleatório entre 1 e intervaloMaximo
            int tempoAleatorio = 1 + (int)(Math.random() * intervaloMaximo);
            System.out.println("Tempo gerado: " + tempoAleatorio + " segundos");
            
            // 3. Cria um cliente
            gestor.criarCliente();
            
            // 4. Atende X tempo
            gestor.atenderTempo(tempoAleatorio);
            
            System.out.println("\nPressione ENTER para continuar ou digite 'SAIR': ");
            String entrada = scanner.nextLine().trim().toUpperCase();
            
            if (entrada.equals("SAIR")) {
                continuar = false;
            }
            
            ciclo++;
        }
    }
    
    /**
     * Lê um inteiro do console com valor padrão
     */
    private static int lerInteiro(String mensagem, int valorPadrao) {
        System.out.print(mensagem);
        String entrada = scanner.nextLine().trim();
        
        if (entrada.isEmpty()) {
            return valorPadrao;
        }
        
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido. Usando valor padrão: " + valorPadrao);
            return valorPadrao;
        }
    }
}