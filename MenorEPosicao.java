import java.util.Scanner;

public class MenorEPosicao {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        // Lê a quantidade de elementos que o vetor terá
        int N = leitor.nextInt();
        int[] X = new int[N];
        
        // Variáveis para rastrear o menor número e o índice correspondente
        int menorValor = 0;
        int posicao = 0;
        
        // Laço para ler os N valores e já verificar o menor
        for (int i = 0; i < N; i++) {
            X[i] = leitor.nextInt();
            
            // No primeiro loop (i == 0), definimos o primeiro número como o menor
            if (i == 0) {
                menorValor = X[i];
                posicao = i;
            } else if (X[i] < menorValor) {
                // Caso encontre um número menor nos próximos loops, atualiza as variáveis
                menorValor = X[i];
                posicao = i;
            }
        }
        
        // Imprime a saída
        System.out.println("Menor valor: " + menorValor);
        System.out.println("Posicao: " + posicao);
        
        leitor.close();
    }
}