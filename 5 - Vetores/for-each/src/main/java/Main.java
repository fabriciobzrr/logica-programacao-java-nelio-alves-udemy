import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        String[] nomes = new String[n];

        for (int i = 0; i < n; i++) {
            nomes[i] = input.next();
        }

        System.out.println("Nomes: ");

        for (String nome : nomes) {
            System.out.println(nome);
        }

        input.close();
    }
}
