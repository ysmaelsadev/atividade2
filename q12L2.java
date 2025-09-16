import java.util.Scanner;

public class q12L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("informe um numero");
        int numero = input.nextInt();

        String resultado = (numero >= 0) ? "positivo"   : "negativo";
        System.out.println(resultado);
        input.close();    
    }
    
}
