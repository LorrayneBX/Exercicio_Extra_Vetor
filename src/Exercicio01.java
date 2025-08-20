import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int qtd, esperado;

        System.out.print("Digite a quantidade de elementos: ");
        qtd = in.nextInt();

        int[] x = new int[qtd];

        for (int i = 0; i < qtd; i++) {
            System.out.print("Digite o valor: ");
            x[i] = in.nextInt();
        }

        if (qtd == 1) {
            System.out.println("É serrilhado");
        }

        if (x[0] == x[1]) {
            System.out.println("Não é serrilhado");
            return;
        } else if (x[0] < x[1]) {
            esperado = 0;
        } else {
            esperado = 1;
        }

        for (int i = 1; i < qtd - 1; i++) {
            if (x[i] == x[i+1]) {
                System.out.println("Não é serrilhado");
            }
            if (esperado == 0 && !(x[i] > x[i+1])) {
                System.out.println("Não é serrilhado");
            }
            if (esperado == 1 && !(x[i] < x[i+1])) {
                System.out.println("Não é serrilhado");
            }
            esperado = 1 - esperado; // inverte o esperado
        }

        System.out.println("É serrilhado");
    }
}
