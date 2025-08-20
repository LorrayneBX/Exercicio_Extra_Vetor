import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int qtd, k;

        System.out.print("Digite a quantidade de elementos: ");
        qtd = in.nextInt();

        int[] x = new int[qtd];

        for (int i = 0; i < qtd; i++) {
            System.out.print("Digite o valor: ");
            x[i] = in.nextInt();
        }

        System.out.print("Digite o valor de k (rotações): ");
        k = in.nextInt();

        k = k % qtd;

        for (int r = 0; r < k; r++) {
            int ultimo = x[qtd - 1];
            for (int i = qtd - 1; i > 0; i--) {
                x[i] = x[i - 1];
            }
            x[0] = ultimo;
        }

        System.out.print("Array rotacionado: ");
        for (int i = 0; i < qtd; i++) {
            System.out.print(x[i] + " ");
        }
        System.out.println();
    }
}

