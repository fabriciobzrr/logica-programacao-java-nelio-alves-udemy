import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int N = input.nextInt();

        int[][] nums = new int[N][N];

        int count = 0;

        for(int i = 0; i < N; i++) {
            for(int j = 0; j < N; j++) {
                nums[i][j] = input.nextInt();

                if (nums[i][j] < 0) {
                    count++;
                }
            }
        }

        System.out.println("Diagonal principal:");
        for(int i = 0; i < N; i++) {
            System.out.print(nums[i][i] + " ");
        }
        System.out.println();
        System.out.println("Negativos: " + count);


            input.close();
    }
}
