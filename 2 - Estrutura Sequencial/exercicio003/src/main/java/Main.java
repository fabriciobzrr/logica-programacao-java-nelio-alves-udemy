import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        String nome1 = input.next();
        int idade1 = input.nextInt();
        String nome2 = input.next();
        int idade2 = input.nextInt();

        double mediaIdade = (idade1 + idade2) / 2.0;

        System.out.printf("A idade média de %s e %s é de %.1f anos.%n", nome1, nome2, mediaIdade);

        input.close();
    }
}
