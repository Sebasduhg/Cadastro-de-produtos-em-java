import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String nome = sc.next();
        System.out.print("Digite o preço do produto: ");
        double preco = sc.nextDouble();
        System.out.print("Digite a quantidade do produto: ");
        int quantidade = sc.nextInt();

        System.out.println("\nProduto cadastrado com sucesso!");
        System.out.println("Nome: " + nome);
        System.out.println("R$: " + preco);
        System.out.println(quantidade + " unidades");

        sc.close();

    }
}