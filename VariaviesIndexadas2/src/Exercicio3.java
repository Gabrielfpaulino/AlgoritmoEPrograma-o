public class Exercicio3 {
    public static void main(String[] args) {
        int[][] matriz = {
                {  5, -3,  8 },
                { -7,  0,  2 },
                { 10, -1, -4 },
                {  0,  6, -9 }
        };
        int positivos = 0;
        int negativos = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > 0) {
                    positivos++;
                } else if (matriz[i][j] < 0) {
                    negativos++;
                }
            }
        }

        System.out.println("Quantidade de números > 0: " + positivos);
        System.out.println("Quantidade de números < 0: " + negativos);
        System.out.println("Total (positivos + negativos): " + (positivos + negativos));
    }
}
