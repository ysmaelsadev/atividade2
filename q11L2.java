import java.util.Scanner;

public class q11L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite uma letra");
        char letra;

        do {
             letra = input.next().toLowerCase().charAt(0);
            switch (letra) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                System.out.println(letra+ " é uma vogal ");                
                break;
                default:
                    System.out.println(letra+ " nao é uma vogal ou foi inserido um caractere que nao seja letra, tente novamente.");
                    break;
            }
        } while (!Character.isLetter(letra)); 
            
        input.close();
    }
    
}
