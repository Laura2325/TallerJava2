import java.util.Scanner;

public class ComparacionEdades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Edad de la primera persona: ");
        int edad1 = sc.nextInt();

        System.out.print("Edad de la segunda persona: ");
        int edad2 = sc.nextInt();

        boolean ambasMayores18 = (edad1 > 18 && edad2 > 18);
        boolean ambasMenores30 = (edad1 < 30 && edad2 < 30);
        boolean algunaMayor50 = (edad1 > 50 || edad2 > 50);

        System.out.println("¿Ambas mayores de 18? " + ambasMayores18);
        System.out.println("¿Ambas menores de 30? " + ambasMenores30);
        System.out.println("¿Alguna mayor de 50? " + algunaMayor50);

        sc.close();
    }
}
