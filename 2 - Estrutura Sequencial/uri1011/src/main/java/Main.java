import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       // (4/3) * pi * R3.
        Scanner input = new Scanner(System.in);

        int R = input.nextInt();
        double pi = 3.14159;

        double volume = (4 / 3.0) * pi * Math.pow(R, 3);

        System.out.printf("VOLUME = %.3f%n", volume);

        input.close();
    }
}
