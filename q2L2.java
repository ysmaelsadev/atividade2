import java.util.Scanner;
public class q2L2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe a temperatura atual");
        float temperatura=input.nextFloat();

        if (temperatura>30) {
            System.out.println("Está calor ");
            
        } else {
            System.out.println("Não está calor");
        }
        input.close();
    }
}
