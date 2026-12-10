import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class ExerciciosAula13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ==========================================
        // BLOCO 01 - SCANNER
        // ==========================================
        // Exercício 01: Solicite o nome do usuário e exiba na tela.
        System.out.print("Ex 01 - Digite seu nome: ");
        String nomeUsuario = scanner.nextLine();
        System.out.println("Nome informado: " + nomeUsuario);

        // Exercício 02: Solicite idade e exiba a informação.
        System.out.print("Ex 02 - Digite sua idade: ");
        int idadeUsuario = Integer.parseInt(scanner.nextLine());
        System.out.println("Idade informada: " + idadeUsuario);

        // Exercício 03: Solicite cidade e profissão.
        System.out.print("Ex 03 - Digite sua cidade: ");
        String cidade = scanner.nextLine();
        System.out.print("Ex 03 - Digite sua profissão: ");
        String profissao = scanner.nextLine();
        System.out.println("Cidade: " + cidade + " | Profissão: " + profissao);

        // Exercício 04: Solicite o nome de um produto.
        System.out.print("Ex 04 - Nome do produto: ");
        String nomeProduto = scanner.nextLine();

        // Exercício 05: Solicite o preço de um produto.
        System.out.print("Ex 05 - Preço do produto: ");
        double precoProduto = Double.parseDouble(scanner.nextLine().replace(",", "."));
        System.out.println("Produto: " + nomeProduto + " - R$ " + precoProduto);

        // ==========================================
        // BLOCO 02 - CONVERSÕES
        // ==========================================
        // Exercício 06: Converter "25" para inteiro.
        String textoInteiro = "25";
        int numConvertido = Integer.parseInt(textoInteiro);
        System.out.println("Ex 06: " + numConvertido);

        // Exercício 07: Converter "150.90" para double.
        String textoDouble = "150.90";
        double doubleConvertido = Double.parseDouble(textoDouble);
        System.out.println("Ex 07: " + doubleConvertido);

        // Exercício 08: Converter 30 para String.
        int numeroOriginal = 30;
        String textoConvertido = String.valueOf(numeroOriginal);
        System.out.println("Ex 08: " + textoConvertido);

        // Exercício 09: Converter 99.8 para int (Casting).
        double valorDecimal = 99.8;
        int valorInteiro = (int) valorDecimal;
        System.out.println("Ex 09: " + valorInteiro);

        // Exercício 10: Solicitar um número como texto e converter para inteiro.
        System.out.print("Ex 10 - Digite um número: ");
        String entradaNumero = scanner.nextLine();
        int numeroDigitado = Integer.parseInt(entradaNumero);
        System.out.println("Número convertido: " + numeroDigitado);

        // ==========================================
        // BLOCO 03 - ARRAYLIST
        // ==========================================
        // Exercício 11: Criar ArrayList de produtos.
        ArrayList<String> produtos = new ArrayList<>();

        // Exercício 12: Adicionar três produtos.
        produtos.add("Mouse Gamer");
        produtos.add("Teclado Mecânico");
        produtos.add("Monitor 24'");

        // Exercício 13: Exibir todos os produtos.
        System.out.println("Ex 13 - Produtos: " + produtos);

        // Exercício 14: Exibir quantidade cadastrada.
        System.out.println("Ex 14 - Quantidade: " + produtos.size());

        // Exercício 15: Remover um produto.
        produtos.remove(1);
        System.out.println("Ex 15 - Após remoção: " + produtos);

        // ==========================================
        // BLOCO 04 - LINKEDLIST
        // ==========================================
        // Exercício 16: Criar LinkedList de cidades.
        LinkedList<String> cidades = new LinkedList<>();

        // Exercício 17: Adicionar cinco cidades.
        cidades.add("Porto Alegre");
        cidades.add("Canoas");
        cidades.add("Gramado");
        cidades.add("Caxias do Sul");
        cidades.add("Pelotas");

        // Exercício 18: Exibir a lista.
        System.out.println("Ex 18 - Cidades: " + cidades);

        // Exercício 19: Remover uma cidade.
        cidades.removeFirst();
        System.out.println("Ex 19 - Após remoção: " + cidades);

        // Exercício 20: Exibir quantidade restante.
        System.out.println("Ex 20 - Restantes: " + cidades.size());

        scanner.close();
    }
}
