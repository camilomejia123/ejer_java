import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        Scanner scans = new Scanner(System.in);

        System.out.print("¿Cuántos términos quieres mostrar? ");
        int n = scans.nextInt();

        int a = 0, b = 1; 

        System.out.println("Serie Fibonacci:");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }

        scans.close();
    }
}
