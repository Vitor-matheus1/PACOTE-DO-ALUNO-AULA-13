import java.util.ArrayList;
import java.util.Scanner;

public class DesafioIntermediario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> precos = new ArrayList<>();

        String continuar;
        do {
            System.out.print("Nome do produto: ");
            nomes.add(scanner.nextLine());

            System.out.print("Preço do produto: ");
            precos.add(Double.parseDouble(scanner.nextLine().replace(",", ".")));

            System.out.print("Deseja cadastrar outro produto? (S/N): ");
            continuar = scanner.nextLine().trim().toUpperCase();
        } while (continuar.equals("S"));

        gerarAnalise(nomes, precos);
        scanner.close();
    }

    public static void gerarAnalise(ArrayList<String> nomes, ArrayList<Double> precos) {
        if (nomes.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        double soma = 0;
        double maior = precos.get(0);
        double menor = precos.get(0);
        String nomeMaior = nomes.get(0);
        String nomeMenor = nomes.get(0);

        for (int i = 0; i < precos.size(); i++) {
            double atual = precos.get(i);
            soma += atual;

            if (atual > maior) {
                maior = atual;
                nomeMaior = nomes.get(i);
            }
            if (atual < menor) {
                menor = atual;
                nomeMenor = nomes.get(i);
            }
        }

        double media = soma / precos.size();

        System.out.println("\n=== RELATÓRIO COMERCIAL ===");
        System.out.println("Total de produtos: " + nomes.size());
        System.out.printf("Maior preço: R$ %.2f (%s)%n", maior, nomeMaior);
        System.out.printf("Menor preço: R$ %.2f (%s)%n", menor, nomeMenor);
        System.out.printf("Preço médio: R$ %.2f%n", media);
    }
}
