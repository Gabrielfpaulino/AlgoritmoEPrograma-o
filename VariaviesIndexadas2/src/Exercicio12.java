import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean[][] valvulas = new boolean[3][3];

        System.out.println("Informe o estado de cada válvula (1 = aberta/true, 0 = fechada/false):");
        for (int i = 0; i < valvulas.length; i++) {
            for (int j = 0; j < valvulas[i].length; j++) {
                System.out.print("Válvula [" + i + "][" + j + "]: ");
                valvulas[i][j] = (sc.nextInt() == 1);
            }
        }

        boolean alerta = false;
        for (int i = 0; i < valvulas.length; i++) {
            boolean todasFalse = true;
            for (int j = 0; j < valvulas[i].length; j++) {
                if (valvulas[i][j]) {
                    todasFalse = false;
                }
            }
            if (todasFalse) {
                alerta = true;
                System.out.println("Linha " + i + " com todas as válvulas em false!");
            }
        }

        if (alerta) {
            System.out.println("ALERTA");
        } else {
            System.out.println("Operação normal: nenhuma linha com todos os estados em false.");
        }
        sc.close();
    }
}
