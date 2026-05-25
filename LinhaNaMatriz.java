import java.util.Locale;
import java.util.Scanner;

public class LinhaNaMatriz {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        leitor.useLocale(Locale.US); // Garante a leitura correta do ponto decimal

        // Lê a linha que será operada
        int L = leitor.nextInt();
        
        // Lê a operação (S para Soma, M para Média)
        String T = leitor.next();
        
        double soma = 0.0;
        
        // Laços aninhados para ler os 144 elementos da matriz 12x12
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) { // j (laço de dentro) representa a coluna atual
                double valor = leitor.nextDouble();
                
                // Se estivermos lendo a linha alvo, já acumulamos o valor
                if (i == L) {
                    soma += valor;
                }
            }
        }
        
        // Se a operação for Média, divide a soma total pela quantidade de colunas (12)
        if (T.equals("M")) {
            soma /= 12.0;
        }
        
        // Imprime o resultado final com uma casa decimal
        System.out.printf(Locale.US, "%.1f\n", soma);
        
        leitor.close();
    }
}