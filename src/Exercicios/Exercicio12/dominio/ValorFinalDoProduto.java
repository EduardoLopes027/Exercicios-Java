package Exercicios.Exercicio12.dominio;

import java.util.Scanner;

public class ValorFinalDoProduto {
    private final Scanner scanner = new Scanner(System.in);
    private double valorDoProduto;
    private double valorFinal;
    private int metodoDePagamento;


    public void coletarDadosPagamento() {
        System.out.print("Digite o valor do produto: ");
        valorDoProduto = scanner.nextDouble();
        while (true) {
            System.out.print("##-------------------Método de pagamento-----------------##\n\n");
            System.out.print("|-------------------------------------------------------|\n");
            System.out.print("| Opção 1 - À Vista em Dinheiro ou Pix                  |\n");
            System.out.print("| Opção 2 - À Vista no cartão de crédito                |\n");
            System.out.print("| Opção 3 - Parcelado no cartão em duas vezes           |\n");
            System.out.print("| Opção 4 - Parcelado no cartão em três vezes ou mais   |\n");
            System.out.print("|-------------------------------------------------------|\n");
            System.out.print("Digite uma opção: ");
            metodoDePagamento = scanner.nextInt();
            scanner.nextLine();
            if (metodoDePagamento >= 1 && metodoDePagamento <= 4) {
                break; // opção válida, sai do loop
            }
            System.out.print("Opção inválida, digite novamente. \n");
        }
    }

    public void calcularDesconto() {

        switch (metodoDePagamento) {
            case 1:
                valorFinal = valorDoProduto - (valorDoProduto * 0.15);
                break;

            case 2:
                valorFinal = valorDoProduto - (valorDoProduto * 0.10);
                break;

            case 3:
                valorFinal = valorDoProduto;
                break;

            case 4:
                valorFinal = valorDoProduto + (valorDoProduto * 0.10);
                break;
        }
    }

    public void exibirValorFinal() {
        System.out.printf("Valor final a ser pago: %.2f%n", valorFinal);
    }

}
