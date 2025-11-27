public class EvaluadorNotasTernario {
    public static void main(String[] args) {
        int nota = 85;
        String resultado = (nota >= 90) ? "Excelente"
                         : (nota >= 70) ? "Aprobado"
                         : (nota >= 50) ? "Reprobado, puedes mejorar"
                         : "Insuficiente";
        System.out.println("Tu resultado es: " + resultado);
    }
}
