# 🪙 Conversor de Moedas

Este projeto é um Conversor de Moedas interativo via terminal, desenvolvido em Java. O sistema consome a [ExchangeRate-API](https://www.exchangerate-api.com/) para obter taxas de câmbio dinâmicas e em tempo real, permitindo a conversão precisa entre diferentes moedas.

Projeto desenvolvido como parte do desafio do programa Oracle Next Education (ONE) - Trilha Back-end.

## 📸 Demonstração
![Demonstração do Conversor no Terminal](![alt text](image.png))

## 🧠 Aprendizados e Competências Desenvolvidas
Durante a construção deste projeto, os seguintes conceitos foram aplicados na prática:
* **Consumo de APIs:** Utilização das classes `HttpClient`, `HttpRequest` e `HttpResponse` do Java para realizar requisições web e conectar a aplicação a um serviço externo.
* **Manipulação e Desserialização de JSON:** Uso da biblioteca Gson (Google) com as ferramentas `JsonParser` e `JsonObject` para extrair dados específicos e transformar o texto JSON em objetos Java (`Records`).
* **Interação no Console:** Criação de menus interativos com a classe `Scanner` e uso do `switch` atualizado do Java 17.
* **Tratamento de Exceções:** Implementação de blocos `try-catch` para lidar com erros de entrada do usuário e falhas de comunicação com a API, evitando que o programa quebre abruptamente.

## 🛠️ Tecnologias Utilizadas
* **Java 17**
* **Gson 2.10.1**
* **Maven**

## 🚀 Como Executar
1. Clone este repositório.
2. Insira a sua chave da ExchangeRate-API na classe `ConsultaMoeda`.
3. No terminal, compile o projeto usando o comando: `mvn clean compile`
4. Execute a aplicação com o comando: `mvn exec:java -Dexec.mainClass="br.com.conversor.Principal" -q`
