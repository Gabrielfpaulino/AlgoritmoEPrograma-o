import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][4];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        // Inicialização segura: começa pelo elemento [0][0]
        int menor = matriz[0][0];
        int lin = 0, col = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                    lin = i;
                    col = j;
                }
            }
        }

        System.out.println("\nMenor valor: " + menor);
        System.out.println("Posição: linha " + lin + ", coluna " + col);
        sc.close();
    }
}
