import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        String nome = input.next();
        double salario = input.nextDouble();
        double vendas = input.nextDouble();

        double comissao = vendas * 15.0 / 100.0;

        double total = salario + comissao;

        System.out.printf("TOTAL = R$ %.2f%n", total);

        input.close();
    }
}
