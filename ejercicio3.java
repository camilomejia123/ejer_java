import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Ingresa un numero: ");
        Integer numero = scan.nextInt();

        Integer suma= 0;

        while (numero > 0) {
            suma += numero % 10; // Suma el último dígito
            numero /= 10;        // Elimina el último dígito
        }
         System.out.println("La suma de los dígitos es: " + suma);
        scan.close();
    }
}
