import java.util.ArrayList;
import java.util.Scanner;

public class Atividade01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> produtos = new ArrayList<>();

        System.out.println("=== CADASTRO DE PRODUTOS TECHSTORE ===");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o nome do " + i + "º produto: ");
            produtos.add(scanner.nextLine());
        }

        System.out.println("\nProdutos cadastrados:");
        for (String p : produtos) {
            System.out.println("- " + p);
        }

        scanner.close();
    }
}
