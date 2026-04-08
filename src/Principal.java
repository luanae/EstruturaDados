import java.util.Scanner;

public class Principal {

    private static Pessoa[] pessoas;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        System.out.println("-----MENU-----");
        System.out.println("Informe o número correspondente da estrutura em que deseja trabalhar: ");
        System.out.println("1 - fila");
        System.out.println("2 - pilha");
        System.out.println("0 - Sair");
        opcao = sc.nextInt();


        switch (opcao){
            case 1:
                System.out.println("Fila");
                break;
            case 2:
                System.out.println("Pilha");
                break;
            default:
                System.out.println("Sair");
        }

    }
}
