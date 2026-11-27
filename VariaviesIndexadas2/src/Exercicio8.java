import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }

        int soma = 0;
        for (int i = 0; i < m.length; i++) {
            soma += m[i][m.length - 1 - i]; // i + j == N - 1
        }

        System.out.println("\nSoma da Diagonal Secundária: " + soma);
        sc.close();
    }
}
