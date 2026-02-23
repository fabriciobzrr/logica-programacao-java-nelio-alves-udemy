import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int codigo = input.nextInt();
        int qtde = input.nextInt();

        double total = 0;

        switch (codigo) {
            case 1:
                total = qtde * 4.0;
                break;
            case 2:
                total = qtde * 4.5;
                break;
            case 3:
                total = qtde * 5.0;
                break;
            case 4:
                total = qtde * 2.0;
                break;
            case 5:
                total = qtde * 1.5;
                break;
            default:
                break;
        }

        System.out.printf("Total: R$ %.2f%n", total);


        input.close();
    }
}
