public class Pilha {

    private static Pessoa[] pessoas;
    public static int topo;

    public static void main(String[] args){
        pessoas = new Pessoa[3];
        topo = 0;

        //adiciona elementos

    }

    // empilhar um item na pilha
    public static void push(Pessoa pessoa) {
        pessoas[topo] = pessoa;
        topo++;
    }

    // remove um item da pilha e retorna ele
    public static Pessoa pop(){
        return pessoas[topo--];
    }

    //retorna o tamanho da pilha
    public static int size() {
        return topo;
    }

    // retorna o elemento que está no topo da pilha
    public static Pessoa StakPop(){
        return pessoas[topo];
    }

    // retorna se a lista estiver vazia
    public static boolean Empty() {
        return (topo <= 0);
    }
}
