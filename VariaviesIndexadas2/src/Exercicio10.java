import java.util.Locale;
import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        double[][] m = new double[3][3];

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextDouble();
            }
        }

        System.out.print("Digite o fator escalar: ");
        double fator = sc.nextDouble();

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = m[i][j] * fator;
            }
        }

        System.out.println("\n--- Matriz multiplicada por " + fator + " ---");
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.printf("%.2f\t", m[i][j]);
            }
            System.out.println();
        }
        sc.close();
    }
}
