import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int minutos =  input.nextInt();

        double conta = 50.0;

        if (minutos > 100.0) {
            conta += (minutos - 100.0) * 2;
            System.out.printf("Conta: %.2f%n", conta);
        } else {
            System.out.printf("Conta: %.2f%n", conta);
        }

        input.close();
    }
}
