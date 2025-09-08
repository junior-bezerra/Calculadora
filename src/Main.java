import java.util.Scanner;
import java.util.InputMismatchException;


public class Main {
    public static void main(String[] args) {
        // Usando try-with-resources para garantir que o Scanner seja fechado automaticamente.
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Digite a operação desejada (Soma (+), Subtração (-), Multiplicação (*), Divisão (/)): ");
            String operacao = sc.nextLine();

            System.out.println("Digite o primeiro número: ");
            // Usando double para permitir números com casas decimais.
            double n1 = sc.nextDouble();

            System.out.println("Digite o segundo número: ");
            double n2 = sc.nextDouble();

            double resultado = 0;
            boolean operacaoValida = true;

            // Usando switch para melhor legibilidade e eficiência.
            switch (operacao) {
                case "+":
                    resultado = n1 + n2;
                    break;
                case "-":
                    resultado = n1 - n2;
                    break;
                case "*":
                    resultado = n1 * n2;
                    break;
                case "/":
                    // Tratamento para divisão por zero.
                    if (n2 != 0) {
                        resultado = n1 / n2;
                    } else {
                        System.out.println("Erro: Divisão por zero não é permitida.");
                        operacaoValida = false;
                    }
                    break;
                default:
                    System.out.println("Operação inválida!");
                    operacaoValida = false;
                    break;
            }

            if (operacaoValida) {
                System.out.println("O resultado da operação é: " + resultado);
            }
        } catch (InputMismatchException e) {
            // Captura o erro se o usuário não digitar um número.
            System.out.println("Erro: Entrada inválida. Por favor, digite apenas números.");
        }
    }
}