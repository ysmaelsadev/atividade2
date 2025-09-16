import java.util.Scanner;

public class q8L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.println("insira um numero inteiro");
        int n1 = input.nextInt();
        System.out.println("insira outro numero inteiro");
        int n2 = input.nextInt();
        System.out.println("insira o ultimo  numero inteiro");
        int n3 = input.nextInt();

        int maiordetodos3 = n1;
        if (n2 > maiordetodos3) {
            maiordetodos3 = n2;
        }

        if (n3 > maiordetodos3) {
            maiordetodos3 = n3;
        }

        System.out.println("O maior número é: " + maiordetodos3);
input.close();
        
    }
}
