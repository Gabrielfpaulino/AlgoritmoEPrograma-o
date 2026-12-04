import java.util.Scanner;
public class Exercicios {



    // ==================== Exercício 1 ====================
    class Exercicio01 {

        // Procedimento: imprime o nome da disciplina dentro de uma moldura de hifens
        public static void exibirCabecalho(String disciplina) {
            String linha = "-".repeat(disciplina.length() + 4);
            System.out.println(linha);
            System.out.println("| " + disciplina + " |");
            System.out.println(linha);
        }

        public static void main(String[] args) {
            exibirCabecalho("Algoritmos e Programação");
        }
    }

    // ==================== Exercício 2 ====================
    class Exercicio02 {

        // Função: converte Celsius para Fahrenheit
        public static double celsiusParaFahrenheit(double celsius) {
            return (celsius * 9 / 5) + 32;
        }

        public static void main(String[] args) {
            double c = 25.0;
            double f = celsiusParaFahrenheit(c);
            System.out.println(c + " °C = " + f + " °F");
            System.out.println(0.0 + " °C = " + celsiusParaFahrenheit(0.0) + " °F");
            System.out.println(100.0 + " °C = " + celsiusParaFahrenheit(100.0) + " °F");
        }
    }

    // ==================== Exercício 3 ====================
    class Exercicio03 {

        // Função: retorna true se o número for par
        public static boolean isPar(int numero) {
            return numero % 2 == 0;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Digite um número inteiro: ");
            int n = sc.nextInt();

            if (isPar(n)) {
                System.out.println(n + " é PAR.");
            } else {
                System.out.println(n + " é ÍMPAR.");
            }
            sc.close();
        }
    }

    // ==================== Exercício 4 ====================
    class Exercicio04 {

        // Função: produto de dois números reais
        public static double multiplicar(double a, double b) {
            return a * b;
        }

        public static void main(String[] args) {
            double resultado = multiplicar(4.5, 3.0);
            System.out.println("4.5 x 3.0 = " + resultado);
        }
    }

    // ==================== Exercício 5 ====================
    class Exercicio05 {

        // Função: média aritmética simples de três notas
        public static double calcularMedia(double n1, double n2, double n3) {
            return (n1 + n2 + n3) / 3;
        }

        public static void main(String[] args) {
            double media = calcularMedia(7.0, 5.5, 6.5);
            System.out.printf("Média: %.2f%n", media);

            if (media >= 6.0) {
                System.out.println("Aprovado");
            } else {
                System.out.println("Reprovado");
            }
        }
    }

    // ==================== Exercício 6 ====================
    class Exercicio06 {

        // Função: 'P' (positivo), 'N' (negativo) ou 'Z' (zero)
        public static char analisarSinal(int numero) {
            if (numero > 0) {
                return 'P';
            } else if (numero < 0) {
                return 'N';
            } else {
                return 'Z';
            }
        }

        public static void main(String[] args) {
            System.out.println("analisarSinal(15)  = " + analisarSinal(15));
            System.out.println("analisarSinal(-8)  = " + analisarSinal(-8));
            System.out.println("analisarSinal(0)   = " + analisarSinal(0));
        }
    }

    // ==================== Exercício 7 ====================
    class Exercicio07 {

        // Procedimento: imprime o caractere 'quantidade' vezes na mesma linha
        public static void desenharLinha(char caractere, int quantidade) {
            for (int i = 0; i < quantidade; i++) {
                System.out.print(caractere);
            }
            System.out.println(); // quebra de linha ao final
        }

        public static void main(String[] args) {
            desenharLinha('*', 15);
            desenharLinha('=', 20);
            desenharLinha('#', 5);
        }
    }

    // ==================== Exercício 8 ====================
    class Exercicio08 {

        // Função: fatorial com estrutura de repetição
        // (long para suportar valores maiores que o limite do int)
        public static long calcularFatorial(int n) {
            long fatorial = 1;
            for (int i = 2; i <= n; i++) {
                fatorial *= i;
            }
            return fatorial;
        }

        public static void main(String[] args) {
            int[] testes = {0, 1, 5, 10, 15};
            for (int n : testes) {
                System.out.println(n + "! = " + calcularFatorial(n));
            }
        }
    }

    // ==================== Exercício 9 ====================
    class Exercicio09 {

        // Função: varre o vetor e retorna o maior elemento
        public static int obterMaior(int[] vetor) {
            int maior = vetor[0]; // começa assumindo o primeiro como maior
            for (int i = 1; i < vetor.length; i++) {
                if (vetor[i] > maior) {
                    maior = vetor[i];
                }
            }
            return maior;
        }

        public static void main(String[] args) {
            int[] dados = {12, 45, 7, 89, 23, 56, -3};
            System.out.println("O maior elemento do vetor é: " + obterMaior(dados));
        }
    }

    // ==================== Exercício 10 ====================
    class Exercicio10 {

        // Função: valida e classifica um triângulo pelos três lados
        public static String classificarTriangulo(double a, double b, double c) {
            // Lados devem ser positivos e cada lado menor que a soma dos outros dois
            if (a <= 0 || b <= 0 || c <= 0
                    || a >= b + c || b >= a + c || c >= a + b) {
                return "Inválido";
            }

            if (a == b && b == c) {
                return "Equilátero";
            } else if (a == b || a == c || b == c) {
                return "Isósceles";
            } else {
                return "Escaleno";
            }
        }

        public static void main(String[] args) {
            System.out.println("(3, 3, 3)  -> " + classificarTriangulo(3, 3, 3));
            System.out.println("(5, 5, 8)  -> " + classificarTriangulo(5, 5, 8));
            System.out.println("(3, 4, 5)  -> " + classificarTriangulo(3, 4, 5));
            System.out.println("(1, 2, 10) -> " + classificarTriangulo(1, 2, 10));
        }
    }

    // ==================== Exercício 11 ====================
    class Exercicio11 {

        // Função: retorna true se o número for primo
        public static boolean isPrimo(int n) {
            if (n < 2) {
                return false;
            }
            for (int i = 2; i * i <= n; i++) { // basta testar até a raiz de n
                if (n % i == 0) {
                    return false;
                }
            }
            return true;
        }

        public static void main(String[] args) {
            System.out.println("Números primos entre 1 e 100:");
            for (int i = 1; i <= 100; i++) {
                if (isPrimo(i)) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }
    }

    // ==================== Exercício 12 ====================
    class Exercicio12 {

        // Função: soma da diagonal principal com laço único (elementos [i][i])
        public static int somarDiagonalPrincipal(int[][] matriz) {
            int soma = 0;
            for (int i = 0; i < matriz.length; i++) {
                soma += matriz[i][i];
            }
            return soma;
        }

        public static void main(String[] args) {
            int[][] m = {
                    {1, 2, 3},
                    {4, 5, 6},
                    {7, 8, 9}
            };
            System.out.println("Soma da diagonal principal: " + somarDiagonalPrincipal(m));
        }
    }
}
