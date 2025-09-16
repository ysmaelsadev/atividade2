import java.util.Scanner;

public class q3L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("digite o numero desejado");
        int numero = input.nextInt();
        if (numero%2==0){
            System.out.println("NUmero par");

        } else {
            System.out.println("ímpar, esse numero");
        }
        input.close();
    }
}
