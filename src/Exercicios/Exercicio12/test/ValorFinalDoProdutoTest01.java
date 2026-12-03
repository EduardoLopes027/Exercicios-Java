package Exercicios.Exercicio12.test;

import Exercicios.Exercicio12.dominio.ValorFinalDoProduto;

public class ValorFinalDoProdutoTest01 {
    static void main() {
        ValorFinalDoProduto valorFinalDoProduto = new ValorFinalDoProduto();
        valorFinalDoProduto.coletarDadosPagamento();
        valorFinalDoProduto.calcularDesconto();
        valorFinalDoProduto.exibirValorFinal();
    }
}
