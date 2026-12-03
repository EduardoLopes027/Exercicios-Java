package Exercicios.Exercicio09.test;

import Exercicios.Exercicio09.dominio.CalculadoraDeIMC;

public class CalculadoraIMCTest01 {
    static void main() {
        CalculadoraDeIMC calculadoraDeIMC = new CalculadoraDeIMC();
        calculadoraDeIMC.lerValores();
        calculadoraDeIMC.calcularIMC();
    }
}
