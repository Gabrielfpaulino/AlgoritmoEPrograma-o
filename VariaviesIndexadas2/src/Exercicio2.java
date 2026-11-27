import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] matriz = new double[2][4];
        double soma = 0; // variável acumuladora

        // Leitura dos valores e acumulação da soma
        System.out.println("Digite os 8 valores da matriz 2x4:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
                soma += matriz[i][j];
            }
        }

        // Exibição da matriz (opcional, ajuda a conferir)
        System.out.println("\nMatriz digitada:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Resultado final
        System.out.println("\nSomatório total: " + soma);

        sc.close();
    }
}
