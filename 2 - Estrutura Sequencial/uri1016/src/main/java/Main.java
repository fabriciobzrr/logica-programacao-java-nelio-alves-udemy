import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura da distância em quilômetros
        double distanciaKm = scanner.nextDouble();

        // Cálculo do tempo em minutos
        double tempoMinutos = distanciaKm * 2;

        // Exibição do resultado
        System.out.printf("%.0f minutos%n", tempoMinutos);

        scanner.close();
    }
}
