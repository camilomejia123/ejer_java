import java.util.Scanner;
public class ejercicio5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);  
        System.out.println("Ingresa un numero: ");
        int numero = scan.nextInt();

        System.out.println("Múltiplos de 3 desde 1 hasta " + numero + ":");
        for (int i = 1; i <= numero; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
        scan.close();
    }
}
