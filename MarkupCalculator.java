import java.util.Scanner;

public class MarkupCalculator {
 public static void main(String [] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o custo do produto: ");
    double custo = sc.nextDouble();

    double markup = 0.7;
    double precoVenda = custo / markup;

    System.out.println("Custo: " + custo);
    System.out.println("Preço de venda: " + precoVenda);

    sc.close();
 }
}
