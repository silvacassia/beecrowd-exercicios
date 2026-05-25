import java.util.Scanner;

public class FibonacciEmVetor {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        // Criando o vetor para pré-calcular o Fibonacci até a posição 60.
        // O tamanho é 61 para incluir os índices de 0 a 60.
        long[] fib = new long[61];
        
        // Definindo os dois primeiros elementos da série
        fib[0] = 0;
        fib[1] = 1;
        
        // Calculando o restante da sequência com base nos anteriores
        for (int i = 2; i <= 60; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }
        
        // Lendo a quantidade de casos de teste
        int T = leitor.nextInt();
        
        // Para cada caso de teste, lemos o valor N e buscamos a resposta direta no vetor
        for (int i = 0; i < T; i++) {
            int N = leitor.nextInt();
            System.out.println("Fib(" + N + ") = " + fib[N]);
        }
        
        leitor.close();
    }
}