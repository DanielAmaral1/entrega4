# Sistema de Cotação de Moedas

Sistema Java em arquitetura MVC que consome a API pública de cotação de moedas da AwesomeAPI.


## Como Usar

1. Execute o sistema
2. Digite o código da moeda desejada (ex: USD, EUR, GBP)
3. Visualize a cotação atual em relação ao Real (BRL)
4. Digite 'sair' para encerrar

## Exemplos de Moedas Suportadas

- USD (Dólar Americano)
- EUR (Euro)
- GBP (Libra Esterlina)
- JPY (Iene Japonês)
- CAD (Dólar Canadense)
- AUD (Dólar Australiano)

## API Utilizada

- **AwesomeAPI**: https://docs.awesomeapi.com.br/api-de-moedas
- **Endpoint**: https://economia.awesomeapi.com.br/last/{MOEDA}-BRL

## Funcionalidades

- Consulta cotação em tempo real
- Interface console simples
- Tratamento de erros
- Parsing manual de JSON
- Arquitetura MVC clara