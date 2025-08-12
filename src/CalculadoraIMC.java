import java.util.Scanner; // 1. Importar Scanner

public class CalculadoraIMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // 2. Crear Scanner

        System.out.println("Peso (kg): ");
        double peso = sc.nextDouble();

        System.out.println("Altura (m): ");
        double altura = sc.nextDouble();

        double imc = peso / (altura * altura);
        int imcEntero = (int) imc;

        System.out.println("IMC: " + imc);
        System.out.println("IMC entero: " + imcEntero);

        sc.close(); // 3. Cerrar Scanner
    }
}

