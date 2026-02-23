import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int N = input.nextInt();
        double[] nums = new double[N];

        for (int i = 0; i < N; i++) {
            String nome = input.next();
            int idade = input.nextInt();
            double altura = input.nextDouble();
        }

        input.close();
    }
}
