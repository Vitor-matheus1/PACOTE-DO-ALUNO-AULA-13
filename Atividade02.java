import java.util.ArrayList;
import java.util.Scanner;

public class Atividade02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Integer> quantidades = new ArrayList<>();

        System.out.print("Quantos produtos deseja registrar no estoque? ");
        int total = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < total; i++) {
            System.out.print("Nome do produto: ");
            nomes.add(scanner.nextLine());

            System.out.print("Quantidade em estoque: ");
            int qtd = Integer.parseInt(scanner.nextLine());
            quantidades.add(qtd);
        }

        System.out.println("\n=== RELATÓRIO DE ESTOQUE ===");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println("Produto: " + nomes.get(i) + " | Qtd: " + quantidades.get(i));
        }

        scanner.close();
    }
}
