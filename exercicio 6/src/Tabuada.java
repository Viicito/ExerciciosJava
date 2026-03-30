import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print(" Digite o numero ");
        int N = entrada.nextInt();

        int multiplicador = 1;

        while (multiplicador <= 10) {
            System.out.println(N + " x " + multiplicador + " = " + (N * multiplicador));
            multiplicador++;
        }

        entrada.close();
    }
}
