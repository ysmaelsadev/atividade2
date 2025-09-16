import java.util.Scanner;

public class q14L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("informe a primeira nota");
        float n1 = input.nextFloat();
        System.out.println("informe a segunda nota ");
        float n2 = input.nextFloat();

        float media = (n1+n2)/2;

        String resultado = (media >= 6) ? "aprovado" : "reprovado";
        System.out.println(resultado);
        input.close();

    }
}
