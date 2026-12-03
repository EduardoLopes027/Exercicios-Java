package Exercicios.Exercicio11.test;

import Exercicios.Exercicio11.dominio.CalcularMediaDoAluno;

public class CalcularMediaDoAlunoTest01 {
    static void main() {
        CalcularMediaDoAluno calcularMediaDoAluno = new CalcularMediaDoAluno();
        calcularMediaDoAluno.coletarDados();
        calcularMediaDoAluno.calcularMedia();
        calcularMediaDoAluno.exibirDados();
    }
}
