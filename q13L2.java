import java.util.Scanner;

public class q13L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("informe a idade");
        int idade = input.nextInt();

        String resultado = (idade >= 18) ? "Maior de idade"   : "Menor de idade";
        System.out.println(resultado);
        input.close();    
    }
    
}