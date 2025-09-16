import java.util.Scanner;

public class q6L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("insira sua idade");
        int idade = input.nextInt();
        if (idade <=12) {
    System.out.println("voce é criança");
        } else if   (idade >=12 && idade <18 ) {
    System.out.println("voce é adolescente");
    } else if (idade>=18 && idade <60){
        System.out.println("voce é adulto ");
        
        } else {
            System.out.println("voce é idoso");
        } input.close();
    }
} 
