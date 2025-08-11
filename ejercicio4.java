import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Ingresa un numero: ");
        Integer numero = scan.nextInt();

        Integer invertido= 0;

        while (numero > 0) {
            int digito = numero % 10;
            invertido = invertido * 10 + digito;
            numero /= 10;
        }
         System.out.println("El número invertido es: " + invertido);
        scan.close();
    }
}
