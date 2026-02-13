import java.util.Scanner;

public class Aula3 {
    public static void main(String[] args) {
//        String nome = "";
//        método para verificar se a String está vazia
//        System.out.println(nome.isEmpty());
//        método para verificar quantidade de caracteres
//        System.out.println(nome.length());

        String nome = "jose";
        var sb = new StringBuilder();
        sb.append("ola seja bem vindo")
                .append("a disciplina de poo")
                .append("2026.1");
        String msg = sb.toString();
        //System.out.println(msg);

//        cast de dados implicito
//        int number = 10;
//        double dNUmber = number;
//        System.out.println(dNUmber);

//        cast de dodos explicito
//        double num = 10.5;
//        int n = (int)num;
//        System.out.println(n);

        var sc = new Scanner(System.in);
        System.out.println("digite sua idade:");
        int idade = sc.nextInt();
        String resultado = (idade >= 18) ? ("Maior de idade") : "Menor de idade";
        System.out.println(resultado);

    }
}
