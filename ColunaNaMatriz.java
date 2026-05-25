import java.util.Locale;
import java.util.Scanner;

public class ColunaNaMatriz {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        leitor.useLocale(Locale.US);

        // Lê a coluna que será operada
        int C = leitor.nextInt();
        
        // Lê a operação (S para Soma, M para Média)
        String T = leitor.next();
        
        double soma = 0.0;
        
        // Laços aninhados para ler os 144 elementos
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                double valor = leitor.nextDouble();
                
                // Se a coluna atual (j) for igual à coluna desejada (C), acumulamos o valor
                if (j == C) {
                    soma += valor;
                }
            }
        }
        
        // Se a operação for Média, divide a soma total pela quantidade de linhas da coluna (12)
        if (T.equals("M")) {
            soma /= 12.0;
        }
        
        // Imprime o resultado final com uma casa decimal
        System.out.printf(Locale.US, "%.1f\n", soma);
        
        leitor.close();
    }
}