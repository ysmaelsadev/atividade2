import java.util.Scanner;

public class q9L2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        int escolha;

        do {
        
        System.out.println("Menu-----------");
        System.out.println("1. Cadastrar");
        System.out.println("2. listar");
        System.out.println("3. Excluir ");
        System.out.println("0. sair");
    
        escolha= input.nextInt();


        switch (escolha) {
            case 1:
             System.out.println("você escolheu cadastrar usuario");
             break;
            case 2:
            System.out.println("voce escolheu a opçao de listar");
            break;
            case 3:
            System.out.println("voce escolheu a opçao de excluir");
            break;
            case 0:
            System.out.println("voce escolheu sair do sistema, encerrando em breve...");
            break;
            default:
            System.out.println("escolha uma opção valida, conforme o menu.");
        }
      } while (escolha!=0);
      input.close();


    }
}
