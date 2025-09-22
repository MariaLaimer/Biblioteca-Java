import java.util.Scanner;

//Como os 2 métodos são static, eles podem ser chamados sem instanciar a classe(Input input = new Input()).
public class Input {
    public static int scanInt(String message, Scanner scan) {
        while (true) {
            try {
                System.out.print(message);
                int value = scan.nextInt();
                return value;
            } catch (Exception e) {
                System.out.println("Valor inválido! Digite um número inteiro!");
            } finally {
                scan.nextLine();
            }
        }
    }

    public static String scanString(String message, Scanner scan) {
        while (true) {
            System.out.print(message);
            String value = scan.nextLine();
            value = value.trim();

            if (value.isEmpty()) {
                System.out.println("Valor inválido!");
            } else {
                return value;
            }
        }
    }
}
