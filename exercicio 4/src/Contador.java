import java.util.Scanner;

public class Contador {
    public static void main (String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite N:");
        int N = entrada.nextInt();

        if (N <=0) {
            System.out.println("Valor invalido. N deve ser maior que zero.");
        } else {
            int contador = 1;

            while (contador <= N) {
                System.out.println(contador);
                contador++;
            }

            System.out.println("Contagem concluida.");
        }

        entrada.close();

        
        }

    }

