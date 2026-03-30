import java.util.Scanner;

public class ClassificacaoTriangulo {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Lado A:");
        int A = entrada.nextInt();

        System.out.print("Lado B:");
        int B = entrada.nextInt();

        System.out.print("Lado C:");
        int C = entrada.nextInt();

        if (A + B > C && A + C > B && B + C > A) {

            if (A == B && B == C) {
                System.out.println("Triângulo Equilátero.");
            } else if (A == B || A == C || B == C) {
                System.out.println("Triângulo Isósceles.");
            } else {
                System.out.println("Triângulo Escaleno.");
            }

        } else {
            System.out.println("Não forma um triângulo.");
        }

        entrada.close();
    }
}
