import java.util.Scanner;

public class Principal {


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int opcao = 1;

        while (opcao != 0) {

            System.out.println("-----MENU-----");
            System.out.println("Informe o número correspondente da estrutura em que deseja trabalhar: ");
            System.out.println("1 - fila");
            System.out.println("2 - pilha");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    Fila.menuFila(sc);
                    break;

                case 2:
                    Pilha.menuPilha(sc);
                    break;

                case 0:
                    System.out.println("Saindo do menu!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        sc.close();
    }
}
