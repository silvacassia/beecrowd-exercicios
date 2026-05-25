import java.util.Scanner;

public class TrocaEmVetorI {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        // Declaração do vetor de 20 posições
        int[] N = new int[20];
        
        // Lendo os 20 valores inteiros
        for (int i = 0; i < 20; i++) {
            N[i] = leitor.nextInt();
        }
        
        // Realizando as trocas (o laço vai só até a metade do vetor)
        for (int i = 0; i < 10; i++) {
            int temp = N[i];               // Guarda o valor da primeira metade
            N[i] = N[19 - i];              // Substitui pelo valor da segunda metade
            N[19 - i] = temp;              // Coloca o valor guardado na segunda metade
        }
        
        // Imprimindo o vetor modificado
        for (int i = 0; i < 20; i++) {
            System.out.println("N[" + i + "] = " + N[i]);
        }
        
        leitor.close();
    }
}