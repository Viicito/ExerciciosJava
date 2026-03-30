import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        double num1 = entrada.nextDouble();
       
        System.out.print("Digite o segundo numero: ");
        double num2 = entrada.nextDouble();

        System.out.println("\nEscolha a operacao:");
        System.out.println("1 - Adicao");
        System.out.println("2 - Subtracao");
        System.out.println("3 - Multiplicacao");
        System.out.println("4 - Divisao");
        System.out.print("Codigo:");
        int codigo = entrada.nextInt();

        switch (codigo) {
            case 1:
                System.out.println("Resultado: " + (num1 + num2));
                break;

            case 2:
                System.out.println("Resultado: " + (num1 - num2)); 
                break;

            case 3:
                System.out.println("Resultado: " + (num1 * num2));
                break;

             case 4:
                if(num2 != 0){
                   System.out.println("Resultado:" + (num1 / num2));
                } else {
                    System.out.println("Erro : divisao por zero!");
                }  
                break;
                
             default:
                System.out.println("Codigo Invalido!");
            }

            entrada.close();

        }

}    


        





    
