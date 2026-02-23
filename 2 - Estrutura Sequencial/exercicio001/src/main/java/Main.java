import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        Locale.setDefault(Locale.US);

        Scanner input = new Scanner(System.in);

        double largura = input.nextDouble();
        double comprimento = input.nextDouble();
        double metroQuadrado = input.nextDouble();

        double area = largura * comprimento;
        double precoTotal = area * metroQuadrado;

        System.out.printf("Area: %.2fm²%n", area);
        System.out.printf("Preço: R$ %.2f%n", precoTotal);

        input.close();

    }
}
