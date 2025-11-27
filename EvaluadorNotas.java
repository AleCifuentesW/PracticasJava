import java.util.Scanner;

public class EvaluadorNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu nota (0 a 100): ");
        int nota = scanner.nextInt();

        if (nota < 0 || nota > 100) {
            System.out.println("Nota inválida. Debe estar entre 0 y 100.");
        } else if (nota >= 90) {
            System.out.println("Excelente 😄");
        } else if (nota >= 70) {
            System.out.println("Aprobado 👍");
        } else if (nota >= 50) {
            System.out.println("Reprobado, puedes mejorar 💪");
        } else {
            System.out.println("Insuficiente 😢");
        }

        scanner.close();
    }
}
