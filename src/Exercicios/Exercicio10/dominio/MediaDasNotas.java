package Exercicios.Exercicio10.dominio;

import java.util.Scanner;

public class MediaDasNotas {
    private final Scanner scanner = new Scanner(System.in);
    private double nota1;
    private double nota2;
    private double nota3;
    private double media;

    public void lerValores(){
        System.out.print("Digite a primeira nota: ");
        nota1 = scanner.nextDouble();
        System.out.print("Digite a segunda nota: ");
        nota2 = scanner.nextDouble();
        System.out.print("Digite a terceira nota: ");
        nota3 = scanner.nextDouble();
    }

    public void calcularValores() {
        media = (nota1 + nota2 + nota3) / 3;
        System.out.printf("A média das notas é: %.2f%n", media);
    }
}
