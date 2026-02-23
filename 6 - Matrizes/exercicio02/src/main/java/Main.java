import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int M = input.nextInt();
        int N = input.nextInt();
        double[][] nums = new double[M][N];

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                nums[i][j] = input.nextDouble();
            }
        }

        double[] vet = new double[M];

        for (int i = 0; i < M; i++) {
            double result = 0.0;
            for (int j = 0; j < N; j++) {
                result += nums[i][j];
            }
            vet[i] = result;
        }

        for (int i = 0; i < M; i++) {
            System.out.printf("%.1f%n", vet[i]);
        }
        input.close();
    }
}
