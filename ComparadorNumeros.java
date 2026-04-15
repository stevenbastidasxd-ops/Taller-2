
public class ComparadorNumeros {
    public static void main(String[] args) {

        int n1 = 18;
        int n2 = 9;
        int n3 = 27;

        int mayor = n1; // se asume inicialmente

        if (n2 > mayor) {
            mayor = n2;
        }

        if (n3 > mayor) {
            mayor = n3;
        }

        System.out.println("Mayor encontrado: " + mayor);
    }
}