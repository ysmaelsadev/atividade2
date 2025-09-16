import java.util.Scanner;

public class q7L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("insira a nota");
        float nota = input.nextFloat();

        if ( nota >=9){
            System.out.println("excelente nota");

        }else if (nota >= 7 && nota <9){
            System.out.println("boa nota ");
        }else if (nota >=5 && nota <7) {
            System.out.println("nota razoalvel");
        } else if (nota >=3 && nota <5){  
            System.out.println("nota ruim");

        }else {
            System.out.println("pesssima nota");
        } input.close();
    }
    
}
