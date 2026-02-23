import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        int[] myVet = new int[n];

        for (int i = 0; i < n; i++) {
            myVet[i] = input.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print(myVet[i]);
        }

        input.close();
    }
}
