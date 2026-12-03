package Exercicios.Exercicio13.dominio;

import java.util.Scanner;

public class MaiorIdade {
    private final Scanner scanner = new Scanner(System.in);
    private String nome;
    private int idade;

    public void coletarDados(){
        System.out.print("Digite o seu nome: ");
        nome = scanner.nextLine();
        System.out.print("Digite sua idade: ");
        idade = scanner.nextInt();
    }

    public void compararIdade(){
        System.out.println("Você é " + (idade < 18 ? "menor de idade." : "maior de idade."));
    }
}
