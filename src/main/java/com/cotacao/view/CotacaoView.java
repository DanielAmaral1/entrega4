package com.cotacao.view;

import com.cotacao.controller.CotacaoController;
import com.cotacao.model.Cotacao;
import java.util.Scanner;

public class CotacaoView {
    private CotacaoController controller;
    private Scanner scanner;
    
    public CotacaoView() {
        this.controller = new CotacaoController();
        this.scanner = new Scanner(System.in);
    }
    
    public void iniciar() {
        System.out.println("=== Sistema de Cotaçao de Moedas ===");
        
        while (true) {
            System.out.print("\nDigite o código da moeda (USD, EUR, etc.) ou 'sair': ");
            String entrada = scanner.nextLine().toUpperCase().trim();
            
            if ("SAIR".equals(entrada)) {
                System.out.println("Encerrando sistema...");
                break;
            }
            
            if (entrada.isEmpty()) {
                System.out.println("Por favor, digite um código válido.");
                continue;
            }
            
            System.out.println("Consultando cotação...");
            Cotacao cotacao = controller.obterCotacao(entrada);
            
            if (cotacao != null) {
                exibirCotacao(cotacao);
            } else {
                System.out.println("Erro: Não foi possível obter a cotação. Verifique o código da moeda.");
            }
        }
        
        scanner.close();
    }
    
    private void exibirCotacao(Cotacao cotacao) {
        System.out.println("\n--- Cotação Atual ---");
        System.out.println("Moeda: " + cotacao.getNome() + " (" + cotacao.getCodigo() + ")");
        System.out.println("Valor: R$ " + cotacao.getValor());
        System.out.println("Data/Hora: " + cotacao.getDataHora());
    }
}