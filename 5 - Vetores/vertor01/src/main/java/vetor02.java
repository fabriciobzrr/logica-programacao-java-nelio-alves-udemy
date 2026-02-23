import java.util.Scanner;

public class vetor02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a quantidade de números a ser testada: ");
        int n = input.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = input.nextInt();
        }

        int pares = 0;
        System.out.print("Numeros pares: ");
        for (int i = 0; i < n; i++) {
            if(nums[i] % 2 == 0) {
                System.out.print(nums[i] + " ");
                pares++;
            }
        }
        System.out.println();

        System.out.println("Quantidade: " + pares);

        input.close();
    }
}
