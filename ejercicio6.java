import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        Scanner scans = new Scanner(System.in);

        System.out.print("Ingresa un número: ");
        int num = scans.nextInt();

        int suma = 0;

        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                suma += i;
            }
        }

        if (suma == num) {
            System.out.println(num + " es un número perfecto.");
        } else {
            System.out.println(num + " no es un número perfecto.");
        }

        scans.close();
    }
}
