import java.util.Scanner;

public class CalculadoraFactorial{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe un número entero positivo");
        int numero = sc.nextInt();
        int factorial = 1;

        if(numero<0){
            System.out.println("Numero no válido");
        }else {
            // Bucle que multiplica desde n hasta 1
            for (int i = 1; i <= numero; i++) {
                System.out.print(i);
                factorial *= i;
                if (i<numero){
                    System.out.print(" x ");
                } else {
                    System.out.print(" = ");
                }
            }
            System.out.println();
            System.out.println(factorial);
        }
    }
}
