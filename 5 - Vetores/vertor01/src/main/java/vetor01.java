import java.util.Scanner;

public class vetor01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a quantidade de números a ser testada: ");
        int n = input.nextInt();
        int[] nums = new int[n];

        System.out.printf("Digite %d números para saber qual o maior e sua posição: %n", n);
        for (int i = 0; i < n; i++) {
            nums[i] = input.nextInt();
        }

        int maior = nums[0];
        int position = 0;

        for (int i = 1; i < n; i++) {
            if(nums[i] > maior) {
                maior = nums[i];
                position = i+1;
            }
        }

        System.out.printf("Maior: %d%n", maior);
        System.out.println("Número na posição: " + position);

        input.close();
    }
}
