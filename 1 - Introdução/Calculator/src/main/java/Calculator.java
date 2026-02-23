public class Calculator {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[2]);

        switch (args[1]) {
            case "+" -> sum(a, b);
            case "-" -> minus(a, b);
            case "x" -> plus(a, b);
            case "/" -> slash(a, b);
            default -> System.out.println("Valores inválidos!");
        }
    }

    static void sum(int a, int b) {
        System.out.println(a + b);
    }

    static void minus(int a, int b) {
        System.out.println(a - b);
    }

    static void plus(int a, int b) {
        System.out.println(a * b);
    }

    static void slash(int a, int b) {
        System.out.println(a / b);
    }
}
