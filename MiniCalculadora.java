import java.util.Scanner;

public class MiniCalculadora {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char continuar = 's';

        while (continuar == 's' || continuar == 'S') {

            System.out.print("Número 1: ");
            double x = sc.nextDouble();

            System.out.print("Número 2: ");
            double y = sc.nextDouble();

            System.out.print("Operador (+, -, *, /): ");
            char op = sc.next().charAt(0);

            double res;

            if (op == '+') {
                res = x + y;
                System.out.println("Resultado: " + res);

            } else if (op == '-') {
                res = x - y;
                System.out.println("Resultado: " + res);

            } else if (op == '*') {
                res = x * y;
                System.out.println("Resultado: " + res);

            } else if (op == '/') {

                if (y == 0) {
                    System.out.println("No se puede dividir para cero");
                } else {
                    res = x / y;
                    System.out.println("Resultado: " + res);
                }

            } else {
                System.out.println("Operador no reconocido");
            }

            System.out.print("¿Desea continuar? (s/n): ");
            continuar = sc.next().charAt(0);
        }

        System.out.println("Fin del programa.");
    }
}