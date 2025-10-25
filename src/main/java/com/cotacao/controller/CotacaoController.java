package com.cotacao.controller;

import com.cotacao.model.Cotacao;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CotacaoController {
    private static final String API_URL = "https://economia.awesomeapi.com.br/last/";
    
    public Cotacao obterCotacao(String codigoMoeda) {
        try {
            String urlCompleta = API_URL + codigoMoeda + "-BRL";
            URL url = new URL(urlCompleta);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            
            return parseJson(response.toString(), codigoMoeda);
            
        } catch (Exception e) {
            System.err.println("Erro ao obter cotação: " + e.getMessage());
            return null;
        }
    }
    
    private Cotacao parseJson(String json, String codigo) {
        try {
            String chave = codigo + "BRL";
            int inicio = json.indexOf("\"" + chave + "\":{") + chave.length() + 4;
            int fim = json.indexOf("}", inicio);
            String dadosMoeda = json.substring(inicio, fim);
            
            Cotacao cotacao = new Cotacao();
            cotacao.setCodigo(extrairValor(dadosMoeda, "code"));
            cotacao.setNome(extrairValor(dadosMoeda, "name"));
            cotacao.setValor(extrairValor(dadosMoeda, "bid"));
            cotacao.setDataHora(extrairValor(dadosMoeda, "create_date"));
            
            return cotacao;
        } catch (Exception e) {
            System.err.println("Erro ao processar JSON: " + e.getMessage());
            return null;
        }
    }
    
    private String extrairValor(String json, String campo) {
        String busca = "\"" + campo + "\":\"";
        int inicio = json.indexOf(busca) + busca.length();
        int fim = json.indexOf("\"", inicio);
        return json.substring(inicio, fim);
    }
}