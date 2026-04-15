
public class EvaluacionRapida {
    public static void main(String[] args) {

        int calificacion = 6;

        String estado = (calificacion >= 7) 
                ? "Estudiante aprobado ✔" 
                : "Estudiante en recuperación ✘";

        System.out.println("Resultado: " + estado);
    }
}