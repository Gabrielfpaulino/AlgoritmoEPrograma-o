import java.util.Locale;
import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        double[][] faturamento = new double[3][3];

        for (int i = 0; i < faturamento.length; i++) {
            for (int j = 0; j < faturamento[i].length; j++) {
                System.out.print("Faturamento [" + i + "][" + j + "]: ");
                faturamento[i][j] = sc.nextDouble();
            }
        }

        System.out.println();
        // Laços invertidos: o externo controla COLUNAS, o interno controla LINHAS
        for (int j = 0; j < faturamento[0].length; j++) {
            double somaColuna = 0.0; // reinicialização a cada coluna
            for (int i = 0; i < faturamento.length; i++) {
                somaColuna += faturamento[i][j];
            }
            double media = somaColuna / faturamento.length;
            System.out.printf("Coluna %d - Média: %.2f%n", j, media);
        }
        sc.close();
    }
}
