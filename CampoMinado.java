import java.util.Random;
import java.util.Scanner;

public class CampoMinado {

    public static void imprimirMatriz(char[][] visivel) {
        for (int i = 0; i < visivel.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < visivel[i].length; j++) {
                System.out.print(visivel[i][j] + " ");
            }
            System.out.println("]");
        }
    }

    public static boolean temBombaAoRedor(int[][] matriz, int linha, int coluna) {
        for (int i = linha - 1; i <= linha + 1; i++) {
            for (int j = coluna - 1; j <= coluna + 1; j++) {
                if (i == linha && j == coluna) {
                    continue;
                }

                if (i >= 0 && i < matriz.length && j >= 0 && j < matriz[0].length) {
                    if (matriz[i][j] == -1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void distribuirBombas(int[][] matriz, int quantidadeBombas) {
        Random random = new Random();
        int bombasColocadas = 0;

        while (bombasColocadas < quantidadeBombas) {
            int linha = random.nextInt(matriz.length);
            int coluna = random.nextInt(matriz[0].length);

            if (matriz[linha][coluna] != -1) {
                matriz[linha][coluna] = -1;
                bombasColocadas++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int linhas, colunas;

        do {
            System.out.print("Digite a quantidade de linhas: ");
            linhas = scanner.nextInt();

            System.out.print("Digite a quantidade de colunas: ");
            colunas = scanner.nextInt();

            if (linhas < 2 || colunas < 2) {
                System.out.println("A matriz deve ter no mínimo 2x2");
            }
        } while (linhas < 2 || colunas < 2);

        int totalCelulas = linhas * colunas;
        int quantidadeBombas;

        do {
            System.out.print("Digite a quantidade de bombas: ");
            quantidadeBombas = scanner.nextInt();

            if (quantidadeBombas <= 0 || quantidadeBombas >= totalCelulas) {
                System.out.println("A quantidade de bombas deve ser maior que 0 e menor que o total de células");
            }
        } while (quantidadeBombas <= 0 || quantidadeBombas >= totalCelulas);

        int[][] matriz = new int[linhas][colunas];
        char[][] visivel = new char[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                visivel[i][j] = '_';
            }
        }

        distribuirBombas(matriz, quantidadeBombas);

        int pontuacao = 0;
        int pontuacaoMaxima = totalCelulas - quantidadeBombas;
        boolean gameOver = false;

        while (!gameOver && pontuacao < pontuacaoMaxima) {
            System.out.println();
            imprimirMatriz(visivel);

            System.out.print("Digite a linha: ");
            int linha = scanner.nextInt() - 1;

            System.out.print("Digite a coluna: ");
            int coluna = scanner.nextInt() - 1;

            if (linha < 0 || linha >= linhas || coluna < 0 || coluna >= colunas) {
                System.out.println("Posição inválida");
            } else if (visivel[linha][coluna] == 'x') {
                System.out.println("Essa posição já foi escolhida");
            } else if (matriz[linha][coluna] == -1) {
                visivel[linha][coluna] = 'b';
                System.out.println("Você encontrou uma bomb");
                gameOver = true;
            } else {
                visivel[linha][coluna] = 'x';
                pontuacao++;

                if (temBombaAoRedor(matriz, linha, coluna)) {
                    System.out.println("Cuidado: bomba próxima");
                }
            }
        }

        System.out.println();

        if (pontuacao == pontuacaoMaxima) {
            System.out.println("Parabéns você ganhou o jogo");
        } else {
            System.out.println("Game Over");
        }

        System.out.println("Pontuação: " + pontuacao);
        imprimirMatriz(visivel);

        scanner.close();
    }
}
