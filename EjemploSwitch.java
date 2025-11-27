public class EjemploSwitch {
    public static void main(String[] args) {
        int numeroDeMes = 3;
        String nombreDelMes;

        switch (numeroDeMes) {
            case 1:
                nombreDelMes = "Enero";
                break;
            case 2:
                nombreDelMes = "Febrero";
                break;
            case 3:
                nombreDelMes = "Marzo";
                break;
            case 4:
                nombreDelMes = "Abril";
                break;
            default:
                nombreDelMes = "Número de mes inválido";
                break;
        }

        System.out.println("El mes es: " + nombreDelMes);
    }
}
