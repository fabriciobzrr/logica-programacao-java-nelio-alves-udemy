import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double A = input.nextDouble() * 2.0;
        double B = input.nextDouble() * 3.0;
        double C = input.nextDouble() * 5.0;

        double media = (A + B + C) / 10;

        System.out.printf("MEDIA = %.1f%n", media);

        input.close();
    }
}
