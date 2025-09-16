import java.util.Scanner;

public class q5l2 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("escolha um numero para comparar");
        int n1 = input.nextInt();
        System.out.println("escolha outro numero para comparar");
        int n2 = input.nextInt();
        if (n1>n2){
            System.out.println(n1 + "é maior que " + n2);
        
        } else if (n2>n1) { System.out.println(n2 + " é maior que  " + n1);
    }   else {
        System.out.println("numeros sao iguais");

    } input.close();
}
}