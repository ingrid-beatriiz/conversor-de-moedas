package br.com.conversor;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        ConsultaMoeda consulta = new ConsultaMoeda();
        int opcao = 0;

        String menu = """
                *********************************************************
                Seja bem-vindo(a) ao Conversor de Moedas!
                
                1) Dólar (USD) => Real Brasileiro (BRL)
                2) Real Brasileiro (BRL) => Dólar (USD)
                3) Euro (EUR) => Real Brasileiro (BRL)
                4) Real Brasileiro (BRL) => Euro (EUR)
                5) Peso Argentino (ARS) => Real Brasileiro (BRL)
                6) Real Brasileiro (BRL) => Peso Argentino (ARS)
                7) Sair
                
                Escolha uma opção válida:
                *********************************************************
                """;

        while (opcao != 7) {
            System.out.println(menu);
            try {
                opcao = leitura.nextInt();

                if (opcao == 7) {
                    System.out.println("Saindo do conversor... Obrigada por utilizar!");
                    break;
                }

                if (opcao < 1 || opcao > 7) {
                    System.out.println("Opção inválida. Tente novamente.");
                    continue;
                }

                System.out.println("Digite o valor que deseja converter:");
                double valor = leitura.nextDouble();

                String moedaBase = "";
                String moedaAlvo = "";

                switch (opcao) {
                    case 1 -> { moedaBase = "USD"; moedaAlvo = "BRL"; }
                    case 2 -> { moedaBase = "BRL"; moedaAlvo = "USD"; }
                    case 3 -> { moedaBase = "EUR"; moedaAlvo = "BRL"; }
                    case 4 -> { moedaBase = "BRL"; moedaAlvo = "EUR"; }
                    case 5 -> { moedaBase = "ARS"; moedaAlvo = "BRL"; }
                    case 6 -> { moedaBase = "BRL"; moedaAlvo = "ARS"; }
                }

              
                Moeda moedaConvertida = consulta.buscaMoeda(moedaBase, moedaAlvo, valor);

                System.out.printf("Valor %.2f [%s] corresponde ao valor final de =>> %.2f [%s]\n\n",
                        valor, moedaBase, moedaConvertida.conversion_result(), moedaAlvo);

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite um número.");
                leitura.nextLine(); 
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
                System.out.println("Finalizando a aplicação.");
                break;
            }
        }
        leitura.close();
    }
}