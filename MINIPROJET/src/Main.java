import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String nome = sc.nextLine();

        System.out.print("Digite o preço: ");
        double preco = sc.nextDouble();

        System.out.print("Digite o estoque: ");
        int estoque = sc.nextInt();

        System.out.print("Digite a quantidade de venda: ");
        int venda = sc.nextInt();

        Produto produto = new Produto(nome, preco, estoque);


        produto.exibirAntes();
        produto.vender(venda);
        produto.exibirDepois();

        sc.close();
    }
}