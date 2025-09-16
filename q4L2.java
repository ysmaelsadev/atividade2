import java.util.Scanner;

public class q4L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("insira a nota final do aluno");
        float Notafinal = input.nextFloat();

        if (Notafinal<6) {
            System.out.println("reprovado");
        } else {
            System.out.println("aprovado");
        } input.close();
    }
}
