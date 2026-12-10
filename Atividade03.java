import java.util.ArrayList;
import java.util.Scanner;

public class Atividade03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> precos = new ArrayList<>();
        ArrayList<Integer> estoques = new ArrayList<>();

        cadastrarProdutos(scanner, nomes, precos, estoques);
        exibirRelatorio(nomes, precos, estoques);

        scanner.close();
    }

    public static void cadastrarProdutos(Scanner sc, ArrayList<String> nomes, ArrayList<Double> precos, ArrayList<Integer> estoques) {
        System.out.print("Quantidade de itens para o catálogo: ");
        int qtd = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < qtd; i++) {
            System.out.println("\n--- Produto " + (i + 1) + " ---");
            System.out.print("Nome: ");
            nomes.add(sc.nextLine());

            System.out.print("Preço (R$): ");
            precos.add(Double.parseDouble(sc.nextLine().replace(",", ".")));

            System.out.print("Estoque: ");
            estoques.add(Integer.parseInt(sc.nextLine()));
        }
    }

    public static void exibirRelatorio(ArrayList<String> nomes, ArrayList<Double> precos, ArrayList<Integer> estoques) {
        System.out.println("\n=== CATÁLOGO COMERCIAL TECHSTORE ===");
        for (int i = 0; i < nomes.size(); i++) {
            double valorTotalItem = precos.get(i) * estoques.get(i);
            System.out.printf("Item: %s | Preço: R$ %.2f | Estoque: %d | Total em estoque: R$ %.2f%n",
                    nomes.get(i), precos.get(i), estoques.get(i), valorTotalItem);
        }
    }
}
