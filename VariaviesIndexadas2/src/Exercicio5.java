import java.util.Locale;
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        double[][] notas = new double[5][3];

        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print("Aluno " + i + " - Nota " + (j + 1) + ": ");
                notas[i][j] = sc.nextDouble();
            }
        }

        System.out.println();
        for (int i = 0; i < notas.length; i++) {
            double somaLinha = 0.0; // reinicialização a cada aluno
            for (int j = 0; j < notas[i].length; j++) {
                somaLinha += notas[i][j];
            }
            double media = somaLinha / notas[i].length;
            System.out.printf("Aluno %d - Média: %.2f%n", i, media);
        }
        sc.close();
    }
}
