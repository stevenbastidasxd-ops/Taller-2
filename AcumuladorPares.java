
import java.util.Scanner;

public class AcumuladorPares {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el valor máximo: ");
        int max = entrada.nextInt();

        int suma = 0;
        int numero = 2;

        while (numero <= max) {
            suma += numero;
            numero += 2; // salto directo a pares
        }

        System.out.println("Total acumulado de pares: " + suma);
    }
}