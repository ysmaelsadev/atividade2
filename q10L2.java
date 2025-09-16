import java.util.Scanner;

public class q10L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int dia;

        do {
        System.out.println("escolha um numero de 1 a 7 >>>>  ");

        dia = input.nextInt();

        switch (dia) {
            case 1:
            System.out.println("é domingo ");
            break;
            case 2:
            System.out.println("Hoje é segunda-feira <!!>");
            break;
            case 3:
            System.out.println("Hoje é terça  (: ");
            break;
            case 4:
            System.out.println("Hoje é quarta ><><) ");
            case 5:
            System.out.println("quintouuu (::)");
            case 6:
            System.out.println("finalmentee, sextou >>>");
            break;
            case 7:
            System.out.println("sabadou, fds ^^");
            break;
            default:
            System.out.println("escolha corretamente, numero invalido.");
            
        }
        } while (dia > 7 || dia <1); 
            
        input.close();
    }    
}
