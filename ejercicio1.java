import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Ingresa un numero: ");
        Integer numero = scan.nextInt();

        if (numero <= 1) {
            System.out.println("El numero NO ES PRIMO " + numero);
        } else {
            for (int i = 2; i < numero; i++) {
                if (numero % i == 0) {
                    System.out.println("El numero NO ES PRIMO " + numero);
                    return;
                }
            }
            System.out.println("El numero es PRIMO " + numero);
        }
        scan.close();
    }
}
