import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int N = input.nextInt();
        double[] nums = new double[N];

        for (int i = 0; i < N; i++) {
            nums[i] = input.nextDouble();
        }

        for (int i = 0; i < N; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

        double sum = 0.0;
        for (int i = 0; i < N; i++) {
            sum += nums[i];
        }

        System.out.printf("Soma: %.2f%n", sum);

        double media = sum / N;

        System.out.printf("Média: %.2f%n", media);

        input.close();
    }
}
