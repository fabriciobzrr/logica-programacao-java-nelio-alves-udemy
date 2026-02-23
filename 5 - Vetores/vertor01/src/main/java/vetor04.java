import java.util.Scanner;

public class vetor04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a quantidade de números a ser testada: ");

        int n = input.nextInt();
        int[] nums = new int[n];

        System.out.printf("Digite %d números: ", n);

        for (int i = 0; i < n; i++) {
            nums[i] = input.nextInt();
        }

        int tot = 0;
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] % 2 == 0) {
                soma += nums[i];
                tot++;
            }
        }

        double media = (double) soma / tot;

        System.out.printf("Média: %.1f%n", media);

        input.close();
    }
}
