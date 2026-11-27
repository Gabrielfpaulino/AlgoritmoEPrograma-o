import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[4][4];

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }

        System.out.print("\nDiagonal Principal: ");
        for (int i = 0; i < m.length; i++) { // laço único: M[i][i]
            System.out.print(m[i][i] + " ");
        }
        System.out.println();
        sc.close();
    }
}
