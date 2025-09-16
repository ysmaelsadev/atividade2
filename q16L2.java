import java.util.Scanner;

public class q16L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Digite o valor da compra: ");
        double valor = input.nextDouble();

        
        double valorFinal = (valor > 100) ? valor * 0.9 : valor;

       
        System.out.println("Valor final da compra: R$ " + valorFinal);

        input.close();
    }
}

