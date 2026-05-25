import java.util.Scanner;

public class PreenchimentoDeVetorI {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        int[] N = new int[10];

        N[0] = leitor.nextInt();

        for (int contador = 1; contador < 10; contador++) {
            N[contador] = N[contador - 1] * 2;
        }

        for (int contador = 0; contador < 10; contador++) {
            System.out.println("N[" + contador + "] = " + N[contador]);
        }

        leitor.close();
    }
}