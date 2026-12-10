import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class DesafioAvancado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> precos = new ArrayList<>();
        ArrayList<Integer> estoques = new ArrayList<>();
        ArrayList<String> categorias = new ArrayList<>();

        LinkedList<String> listaPremium = new LinkedList<>();
        LinkedList<String> listaPromocao = new LinkedList<>();

        cadastrarItens(scanner, nomes, precos, estoques, categorias, listaPremium, listaPromocao);
        exibirRelatorioFinal(nomes, precos, estoques, categorias, listaPremium, listaPromocao);

        scanner.close();
    }

    public static void cadastrarItens(
            Scanner sc,
            ArrayList<String> nomes,
            ArrayList<Double> precos,
            ArrayList<Integer> estoques,
            ArrayList<String> categorias,
            LinkedList<String> premium,
            LinkedList<String> promocao) {

        String opcao;
        do {
            System.out.println("\n=== NOVO PRODUTO TECHSTORE ===");
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Preço (R$): ");
            double preco = Double.parseDouble(sc.nextLine().replace(",", "."));

            System.out.print("Estoque: ");
            int estoque = Integer.parseInt(sc.nextLine());

            String classificacao = classificarPreco(preco);

            nomes.add(nome);
            precos.add(preco);
            estoques.add(estoque);
            categorias.add(classificacao);

            if (classificacao.equals("PREMIUM")) {
                premium.add(nome + " (R$ " + String.format("%.2f", preco) + ")");
            } else if (classificacao.equals("PROMOÇÃO")) {
                promocao.add(nome + " (R$ " + String.format("%.2f", preco) + ")");
            }

            System.out.print("Cadastrar outro item? (S/N): ");
            opcao = sc.nextLine().trim().toUpperCase();
        } while (opcao.equals("S"));
    }

    public static String classificarPreco(double preco) {
        if (preco <= 100.0) {
            return "PROMOÇÃO";
        } else if (preco <= 500.0) {
            return "NORMAL";
        } else {
            return "PREMIUM";
        }
    }

    public static void exibirRelatorioFinal(
            ArrayList<String> nomes,
            ArrayList<Double> precos,
            ArrayList<Integer> estoques,
            ArrayList<String> categorias,
            LinkedList<String> premium,
            LinkedList<String> promocao) {

        if (nomes.isEmpty()) {
            System.out.println("Nenhum dado para exibir.");
            return;
        }

        double somaPrecos = 0;
        System.out.println("\n==========================================");
        System.out.println("       CATÁLOGO GERAL TECHSTORE");
        System.out.println("==========================================");

        for (int i = 0; i < nomes.size(); i++) {
            somaPrecos += precos.get(i);
            System.out.printf("%d. %s | R$ %.2f | Estoque: %d | [%s]%n",
                    (i + 1), nomes.get(i), precos.get(i), estoques.get(i), categorias.get(i));
        }

        double media = somaPrecos / precos.size();

        System.out.println("\n--- RESUMO GERENCIAL ---");
        System.out.println("Quantidade cadastrada: " + nomes.size());
        System.out.printf("Preço médio: R$ %.2f%n", media);
        System.out.println("Produtos PREMIUM: " + (premium.isEmpty() ? "Nenhum" : premium));
        System.out.println("Produtos em PROMOÇÃO: " + (promocao.isEmpty() ? "Nenhum" : promocao));
    }
}
