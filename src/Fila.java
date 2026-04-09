import java.util.Scanner;

public class Fila {

    // armazena os elementos
    public static Pessoa[] fila;
    // mostra a posição final da fila e a quantidade de elementos
    public static int fim;

    public static void main(String[] args){
        fila = new Pessoa[5];
        fim = 0;

        Scanner sc = new Scanner(System.in);
        menuFila(sc);
    }

    public static void menuFila(Scanner sc){

        // Garante que a fila esteja inicializada se for chamada por outra classe
        if (fila == null) {
            fila = new Pessoa[5];
            fim = 0;
        }
        int opcao = 1;

        // enquanto a opção selecionada for diferente de 0 ele continua no looping
        while (opcao != 0) {
            System.out.println();
            System.out.println("-----MENU FILA-----");
            System.out.println("Informe o número correspondente do que deseja: ");
            System.out.println("1 - Inserir pessoa");
            System.out.println("2 - Remover pessoa");
            System.out.println("3 - Visualizar primeiro elemento");
            System.out.println("4 - Visualizar todos os elementos");
            System.out.println("5 - Verificar se está vazia");
            System.out.println("6 - Verificar se está cheia");
            System.out.println("7 - Mostrar tamanho");
            System.out.println("8 - Limpar Fila");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            System.out.println();
            System.out.println("Opcção escolhida: " + opcao);
            System.out.println();

            switch (opcao) {
                case 1:
                    enqueue(Pessoa.addPessoa(sc));
                    break;

                case 2:
                    Pessoa removido = dequeue();
                    if (removido != null) {
                        System.out.println("Elemento removido: " + removido);
                    }
                    break;

                case 3:
                    Pessoa primeiro = front();
                    if (primeiro != null) {
                        System.out.println("Primeiro elemento: " + primeiro);
                    }
                    break;

                case 4:
                    display();
                    break;

                case 5:
                    System.out.println(isEmpty() ? "Fila vazia!" : "Fila não está vazia!");
                    break;

                case 6:
                    System.out.println(isFull() ? "Fila cheia!" : "Fila não está cheia!");
                    break;

                case 7:
                    System.out.println("Tamanho da fila: " + size());
                    break;

                case 8:
                    clear();
                    System.out.println("Fila limpa!!");
                    break;

                case 0:
                    System.out.println("Saindo do menu da fila!");
                    break;

                // se o usuario colocar uma opção inexistente
                default:
                    System.out.println("Opcão inválida!");
            }
        }
    }

    // insere um elemento no final da fila
    public static void enqueue(Pessoa p){
        if (isFull()) {
            System.out.println("Fila cheia, elemento não pode ser inserido!");
            return;
        }
        fila[fim] = p;
        fim++;
    }

    //remover da fila
    public static Pessoa dequeue(){
        // verifica se n ta vazio
        if (!isEmpty()) {
            Pessoa pessoa = fila[0];
            for(int i = 0; i < size() - 1; i++){
                fila[i] = fila[i + 1];
            }
            fim--;
            return pessoa;
        }
        System.out.println("Fila vazia!!");
        return null;
    }

    // verificar se a fila está cheia
    public static boolean isFull(){
        // Se o fim chegou ao limite do array, está cheia
        return fim == fila.length;
    }

    //verificar se a fila está vazia
    public static boolean isEmpty(){
        // Se o tamanho for 0, está vazia
        return size() == 0;
    }

    // mostra o tamanho
    public static int size(){
        return fim;
    }

    // mostra o primeiro elemento
    public static Pessoa front(){
        if (isEmpty()) {
            System.out.println("Fila vazia!");
            return null;
        }
        return fila[0];
    }

    // percorre e mostra todos os elementos
    public static void display(){
        if (isEmpty()) {
            System.out.println("Fila vazia!");
            return;
        }
        for(int i = 0; i < size(); i++){
            System.out.println(fila[i]);
        }
    }

    // limpa a fila
    public static void clear(){
        fim = 0;
    }
}
