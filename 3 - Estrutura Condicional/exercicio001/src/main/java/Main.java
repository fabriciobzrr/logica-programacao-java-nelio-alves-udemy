import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double nota1 =  input.nextDouble();
        double nota2 = input.nextDouble();

        double notaFinal = nota1 + nota2;

        System.out.printf("Nota Final: %.1f%n", notaFinal);

        if (notaFinal < 60.0) {
            System.out.println("Reprovado");
        } else {
            System.out.println("Aprovado");
        }

        input.close();
    }
}
