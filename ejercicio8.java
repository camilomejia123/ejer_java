import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner scans = new Scanner(System.in);

        int pares = 0;
        int impares = 0;

        System.out.println("Ingrese 10 números:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            int num = scans.nextInt();

            if (num % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("\nCantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);

        scans.close();
    }
}
