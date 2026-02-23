import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int idade = input.nextInt();

        int i = 0;
        int total = 0;
        while(idade >= 0) {
            total = total + idade;
            i++;
            idade = input.nextInt();
        }

        if (i > 0) {
            double media = (double) total / i;
            System.out.printf("%.2f%n", media);
        } else {
            System.out.println("Não foi possível calcular.");
        }

        input.close();
    }
}
