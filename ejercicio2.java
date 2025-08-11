import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Ingresa un numero: ");
        Integer numero = scan.nextInt();

        Integer cantidad= numero.toString().length();
        System.out.println("La cantidad de digitos es: " + cantidad);
        scan.close();
    }
}
