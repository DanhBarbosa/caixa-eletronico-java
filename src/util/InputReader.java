package util;

import java.util.Scanner;

public class InputReader {

    private final Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    public int lerOpcaoInt(String mensagem, int min, int max) {
        while (true) {
            System.out.print(mensagem);
            try {
                int opcao = Integer.parseInt(scanner.nextLine().trim());
                if (opcao < min || opcao > max) {
                    System.out.printf("Digite um número entre %d e %d.%n", min, max);
                    continue;
                }
                return opcao;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite apenas números.");
            }
        }
    }

    public double lerValorDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número (ex: 100.00).");
            }
        }
    }
}