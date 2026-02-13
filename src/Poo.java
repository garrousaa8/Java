import java.util.Scanner;

public class Poo {
    public static int x(int a, int b){
        return a + b;
    }
    public static void xWithoutReturn(double a, double b){
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        int result = x(5,5);
        System.out.println(result);

        xWithoutReturn(15,20);

        for(String argumentos: args){
            System.out.println(argumentos);
        }
        Scanner sc = new Scanner(System.in);
        //um ou outro
        var sc1 = new Scanner(System.in);
        System.out.print("digite o primeiro numero:");
        var num1 = sc.nextDouble();
        System.out.print("digite o segundo numero:");
        var num2 = sc.nextDouble();
        xWithoutReturn(num1,num2);

    }
}