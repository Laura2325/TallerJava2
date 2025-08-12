import java.util.Scanner;

public class CompararEdades {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Edad de Pepito: ");
        int edadPepito = sc.nextInt();

        System.out.print("Edad de Juan: ");
        int edadJuan = sc.nextInt();

        if (edadPepito > edadJuan) {
            System.out.println("Pepito es mayor que Juan");
        } else if (edadPepito < edadJuan) {
            System.out.println("Pepito es menor que Juan");
        } else {
            System.out.println("Pepito y Juan tienen la misma edad");
        }

        sc.close();
    }
}
