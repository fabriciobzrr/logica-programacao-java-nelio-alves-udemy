import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num = input.nextInt();
        int hours = input.nextInt();
        double payment = input.nextDouble();

        double total = hours * payment;

        System.out.println("NUMBER = " + num);
        System.out.printf("SALARY = U$ %.2f%n", total);

        input.close();
    }
}
