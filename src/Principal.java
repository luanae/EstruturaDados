import java.util.Scanner;

public class Principal {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int opcao = 1;

        // Enquanto a opção for diferente de 0, o menu continua rodando
        while (opcao != 0) {
            System.out.println("-----MENU-----");
            System.out.println("Informe o número correspondente da estrutura em que deseja trabalhar: ");
            System.out.println("1 - fila");
            System.out.println("2 - pilha");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();
            System.out.println("Opcção escolhida: " + opcao);
            System.out.println();

            // direciona para o módulo escolhido
            switch (opcao){
                case 1:
                    // chama o menu da fila
                    Fila.menuFila(sc);
                    break;

                case 2:
                    // chama o menu da pilha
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
