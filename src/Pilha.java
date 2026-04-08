import java.util.Scanner;

public class Pilha {

    public static Pessoa[] pessoas;
    public static int topo;

    public static void main(String[] args) {
        pessoas = new Pessoa[5];
        topo = 0;

        Scanner sc = new Scanner(System.in);
        menuPilha(sc);
    }

    public static void menuPilha(Scanner sc) {

        if (pessoas == null) {
            pessoas = new Pessoa[5];
            topo = 0;
        }
        int opcao = 1;

        while (opcao != 0) {
            System.out.println("-----MENU PILHA-----");
            System.out.println("Informe o número correspondente do que deseja: ");
            System.out.println("1 - Empilhar elemento");
            System.out.println("2 - Desempilhar elemento");
            System.out.println("3 - Visualizar elemento do topo");
            System.out.println("4 - Exibir todos os elementos");
            System.out.println("5 - Verificar se está vazia");
            System.out.println("6 - Verificar se está cheia");
            System.out.println("7 - Mostrar tamanho");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();

            switch (opcao){
                case 1:
                    push(Pessoa.addPessoa(sc));
                    break;

                case 2:
                    Pessoa removido = pop();
                    if (removido != null) {
                        System.out.println("Elemento removido: " + removido);
                    }
                    break;

                case 3:
                    Pessoa topo = peek();
                    if (topo != null) {
                        System.out.println("Elemento do topo: " + topo);
                    }
                    break;

                case 4:
                    display();
                    break;

                case 5:
                    System.out.println(isEmpty() ? "Pilha vazia!" : "Pilha não está vazia!");
                    break;

                case 6:
                    System.out.println(isFull() ? "Pilha cheia!" : "Pilha não está cheia!");
                    break;

                case 7:
                    System.out.println("Tamanho da pilha: " + size());
                    break;

                case 0:
                    System.out.println("Saindo do menu da pilha!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    // empilhar um item na pilha
    public static void push(Pessoa pessoa){
        if (isFull()) {
            System.out.println("Pilha cheia!");
            return;
        }
        pessoas[topo] = pessoa;
        topo++;
    }

    // remove um item da pilha e retorna ele
    public static Pessoa pop(){
        if (isEmpty()) {
            System.out.println("Pilha vazia!");
            return null;
        }
        return pessoas[--topo];
    }

    //retorna o tamanho da pilha
    public static int size() {
        return topo;
    }

    // retorna o elemento que está no topo da pilha
    public static Pessoa peek(){
        if (isEmpty()) {
            System.out.println("Pilha vazia!");
            return null;
        }
        return pessoas[topo - 1];
    }

    // retorna se a lista estiver vazia
    public static boolean isEmpty() {
        return (topo <= 0);
    }

    // verifica se a pilha estiver cheia
    public static boolean isFull(){
        return topo == pessoas.length;
    }

    // exibe todos os elementos
    public static void display() {
        if (isEmpty()) {
            System.out.println("Pilha vazia!");
            return;
        }
        for (int i = topo - 1; i >= 0; i--) {
            System.out.println(pessoas[i]);
        }
    }
}
