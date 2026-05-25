import java.util.Locale;
import java.util.Scanner;

public class SelecaoEmVetorI {
    public static void main(String[] args) {
        // Configurando o Scanner para aceitar ponto como separador decimal
        Scanner leitor = new Scanner(System.in);
        leitor.useLocale(Locale.US);

        // Declaração do vetor de 100 posições
        double[] A = new double[100];

        // Lendo os 100 valores
        for (int i = 0; i < 100; i++) {
            A[i] = leitor.nextDouble();
        }

        // Verificando e imprimindo os valores menores ou iguais a 10
        for (int i = 0; i < 100; i++) {
            if (A[i] <= 10.0) {
                // %.1f formata a saída para ter apenas uma casa decimal
                System.out.printf(Locale.US, "A[%d] = %.1f\n", i, A[i]);
            }
        }

        leitor.close();
    }
}