import java.util.Scanner;

public class vetor03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a quantidade de números a ser testada: ");

        int n = input.nextInt();
        int[] numsA = new int[n];
        int[] numsB = new int[n];

        // Numeros A
        System.out.println("Digite a primeira sequencia:");
        for (int i = 0; i < n; i++) {
            numsA[i] = input.nextInt();
        }

        // Numeros B
        System.out.println("Digite a segunda sequencia:");
        for (int i = 0; i < n; i++) {
            numsB[i] = input.nextInt();
        }

        // Numeros C
        System.out.print("Terceira sequencia gerada: ");
        int[] numsC = new int[n];;
        for (int i = 0; i < n; i++) {
            numsC[i] = numsA[i] + numsB[i];
            System.out.print(numsC[i] + " ");
        }

        input.close();
    }
}
