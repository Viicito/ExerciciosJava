import java.util.Scanner;

public class SomaAteZero {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero = 1; // começa diferente de 0
        int soma = 0;

        while (numero != 0) {
            System.out.print("Digite um número (0 para encerrar): ");
            numero = entrada.nextInt();

            if (numero != 0) {
                soma += numero;
            }
        }

        System.out.println("Soma total: " + soma);

        entrada.close();
    }
}
