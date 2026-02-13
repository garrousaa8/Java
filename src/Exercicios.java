import java.util.Locale;
import java.util.Scanner;

public class Exercicios {
    public static void main(String[] args) {


//        Scanner numero = new Scanner(System.in);
//        System.out.print("digite um número:");
//        int v1 = numero.nextInt();
//        System.out.print("digite outro número:");
//        int v2 = numero.nextInt();
//        int soma = v1 + v2;
//        System.out.print("A soma entre os dois números é:"  +  soma);

//        Scanner n = new Scanner(System.in);
//        System.out.print("digite um número:");
//        double n1 = n.nextDouble();
//        System.out.print("digite outro número:");
//        double n2 = n.nextDouble();
//        double somar = n1 + n2;
//        System.out.println("a soma dos valores é:"+ somar);

//        Scanner imc = new Scanner(System.in);
//        System.out.print("digite seu peso:");
//        double peso = imc.nextDouble();
//        System.out.print("digite sua altura:");
//        double altura = imc.nextDouble();
//        double multi = altura * altura;
//        double divisao = peso / multi;
//        System.out.println("seu imc é:" + divisao);

        Scanner media = new Scanner(System.in);
        System.out.print("digite sua primeira nota:");
        double av1 = media.nextDouble();
        System.out.print("digite sua segunda nota:");
        double av2 = media.nextDouble();
        System.out.print("digite sua terceira nota:");
        double av3 = media.nextDouble();
        double divisao = (av1 + av2 + av3) / 3;
//para deixar apenas um número após a vírgula. Ex: 7,5 ao invés de 7,57834
        System.out.printf("sua média é: %.1f", divisao);



    }
}
