import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char resp;
        do {
            System.out.print("Digite a temperatura em Celcius: ");

            double C = input.nextDouble();
            double F = ((9 * C) / 5) + 32;

            System.out.printf("Equivalente em Fahrenheit: %.1f%n", F);
            System.out.println("Deseja repetir? (s/n)");
            resp = input.next().charAt(0);

        } while (resp != 'n');


        input.close();
    }
}
