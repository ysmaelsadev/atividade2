import java.util.Scanner;
public class q1L2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe sua idade");
        int idade = input.nextInt();

        if (idade>=18) {
            System.out.println("Voce é maior de idade");
            
        } else {
            System.out.println("menor de idade");
        }
        input.close();
    }
}