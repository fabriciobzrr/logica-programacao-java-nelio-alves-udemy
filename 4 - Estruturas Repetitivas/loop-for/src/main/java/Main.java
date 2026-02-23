import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int total = 0;

        for(int i = 0; i < n; i++) {
            int a =  input.nextInt();
            total = total + a;
        }

        System.out.println("O Total: " + total);

        input.close();
    }
}
