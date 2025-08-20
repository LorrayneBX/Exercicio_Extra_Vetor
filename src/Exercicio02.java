import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int qtd;

        System.out.print("Digite a quantidade de elementos: ");
        qtd = in.nextInt();

        int[] x = new int[qtd];

        for (int i = 0; i < qtd; i++) {
            System.out.print("Digite o valor: ");
            x[i] = in.nextInt();
        }

        int erro = 0;

        for (int i = 0; i < qtd / 2; i++) {
            if (x[i] != x[qtd - 1 - i]) {
                erro = 1;
                break;
            }
        }

        if (erro == 0) {
            System.out.println("É palíndromo");
        } else {
            System.out.println("Não é palíndromo");
        }
    }
}


