import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite a quantidade de pessoas:");
        int n = input.nextInt();

        System.out.println("Digite o NOME, IDADE e ALTURA:");
        String[] nomes = new String[n];
        int[] idades = new int[n];
        double[] alturas = new double[n];

        for (int i = 0; i < n; i++) {
            nomes[i] = input.next();
            idades[i] = input.nextInt();
            alturas[i] = input.nextDouble();
        }

        double total = 0;
        for (int i = 0; i < n; i++) {
            total += alturas[i];
        }

        double media = total / n;
        System.out.printf("MEDIA: %.2f%n", media);

        int count = 0;
        for (int i = 0; i < n; i++) {
            if(idades[i] < 16) {
                count++;
            }
        }

        double media2 = count * 100.0 / n;

        System.out.printf("Menor que 16 anos: %.1f%%%n", media2);

        input.close();
    }
}
