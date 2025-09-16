import java.util.Scanner;

public class q17L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("diga um dos lados do triangulo");
        float l1 = input.nextFloat();
         System.out.println("diga o segundo do triangulo");
        float l2 = input.nextFloat();
         System.out.println("diga o terceiro  lado do triangulo");
        float l3 = input.nextFloat();
         if (l1 == 2 && 2 == l3) {
                System.out.println("Triângulo Equilátero (3 lados iguais)");
            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                System.out.println("Triângulo Isósceles (2 lados iguais)");
            } else {
                System.out.println("Triângulo Escaleno (3 lados diferentes)");
            }
        input.close();
        
        

    }
    
}
