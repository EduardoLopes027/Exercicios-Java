package Exercicios.Exercicio11.dominio;

import java.util.Scanner;

public class CalcularMediaDoAluno {
    private final Scanner scanner = new Scanner(System.in);
    private static final int MEDIA_FINAL = 7;
    private String nome;
    private double nota1;
    private double nota2;
    private double nota3;
    private double nota4;
    private double media;

    public void coletarDados(){
        System.out.print("Digite o nome do aluno: ");
        nome = scanner.nextLine();
        System.out.print("Digite a primeira nota: ");
        nota1 = scanner.nextDouble();
        System.out.print("Digite a segunda nota: ");
        nota2 = scanner.nextDouble();
        System.out.print("Digite a terceira nota: ");
        nota3 = scanner.nextDouble();
        System.out.print("Digite a quarta nota: ");
        nota4 = scanner.nextDouble();
    }

    public void calcularMedia(){
        media = (nota1+nota2+nota3+nota4) / 4;
    }

    public void exibirDados(){
        System.out.println("Nome: "+ nome);
        System.out.println("Situação: " + (media >= MEDIA_FINAL ? "Aprovado" : "Reprovado"));
    }
}
