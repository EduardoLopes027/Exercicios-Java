package Exercicios.Exercicio09.dominio;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class CalculadoraDeIMC {
    Scanner scanner = new Scanner(System.in);
    private double altura;
    private double peso;
    private double imc;

    public void lerValores(){
        System.out.print("Digite o seu peso: ");
        peso = scanner.nextDouble();
        System.out.print("Digite a sua altura: ");
        altura = scanner.nextDouble();
    }

    public void calcularIMC(){
        imc = peso / (altura * altura);
        System.out.println(imprimirValores());
    }

    public String imprimirValores(){
        if(imc < 18.5) return "Abaixo do peso";
        if(imc < 25) return "Peso ideal (parabéns)";
        if(imc < 30) return "Levemente acima do peso";
        if(imc < 35) return "Obesidade grau I";
        if(imc < 40) return "Obesidade grau II (severa)";
        else return "Obesidade grau III (mórbida)";
}

}
