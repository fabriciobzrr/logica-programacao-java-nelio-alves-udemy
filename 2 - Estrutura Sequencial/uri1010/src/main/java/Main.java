import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Peça 1
        int cod1 = input.nextInt();
        int qtde1 = input.nextInt();
        double valor1 = input.nextDouble();

        // Peça 2
        int cod2 = input.nextInt();
        int qtde2 = input.nextInt();
        double valor2 = input.nextDouble();

        double total = (qtde1 * valor1) + (qtde2 * valor2);

        System.out.printf("VALOR A PAGAR: R$ %.2f%n", total);

        input.close();

    }
}
