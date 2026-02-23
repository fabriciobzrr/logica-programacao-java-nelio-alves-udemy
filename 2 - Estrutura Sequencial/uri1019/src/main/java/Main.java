import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int N = input.nextInt();

        int hora = N / 3600;
        int resto = N % 3600;

        int min = resto / 60;
        int seg = resto % 60;

        System.out.println(hora + ":" + min + ":" + seg);

        input.close();
    }
}
