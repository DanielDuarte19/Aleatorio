import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random aleatorio = new Random();
        int num1;
        int num2;
        int suma1 = 0;
        int suma2 = 0;

        do {
            num1 = aleatorio.nextInt((6 - 1) + 1) + 1;
            num2 = aleatorio.nextInt((6 - 1) + 1) + 1;

            System.out.println("| Lanzamiento de dados |");
            System.out.println("Dado 1 | " + num1);
            System.out.println("Dado 2 | " + num2);

            suma1 += num1;
            suma2 += num2;

        } while (num1 != num2);

        System.out.println("La suma del dado 1 es: " + suma1);
        System.out.println("La suma del dado 2 es: " + suma2);

        if (suma1 > suma2) {
            System.out.println("La suma mayor es la del dado 1: " + suma1);
        } else if (suma2 > suma1) {
            System.out.println("La suma mayor es la del dado 2: " + suma2);
        } else {
            System.out.println("Ambas sumas son iguales");
        }
    }
}