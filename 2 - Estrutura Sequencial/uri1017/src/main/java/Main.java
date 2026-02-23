import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int litro = 12;
        int tempo = input.nextInt();
        int vel = input.nextInt();

        double consumeLitro = (double) tempo / litro;

        double total = consumeLitro * vel;
        System.out.printf("%.3f%n", total);

        input.close();
    }
}
