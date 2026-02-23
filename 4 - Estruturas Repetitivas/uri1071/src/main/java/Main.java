import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int X = input.nextInt();
        int Y = input.nextInt();

        int min, max;
        if (X < Y) {
            min = X;
            max = Y;
        } else {
            min = Y;
            max = X;
        }

        int soma = 0;
        for (int i = min + 1; i < max; i++) {
            if (i % 2 != 0) {
                soma += i;
            }
        }

        System.out.println(soma);

    }
}
