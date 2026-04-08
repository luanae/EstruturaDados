import java.util.Scanner;

public class Pessoa {

    public String nome;
    public int idade;
    public String profissao;

    public Pessoa(String nome, int idade, String profissao){
        this.nome = nome;
        this.idade = idade;
        this.profissao = profissao;
    }

    public static Pessoa addPessoa(Scanner sc){
        System.out.println("Nome: ");
        String nome = sc.nextLine();
        System.out.println("Idade: ");
        int idade = sc.nextInt();
        System.out.println("Profissão: ");
        String profissao = sc.nextLine();
        System.out.println();
        return new Pessoa(nome, idade, profissao);
    }

    @Override
    public String toString(){
        return "Nome: " + this.nome + ", Idade: " + this.idade + ", Profissão: " + this.profissao;
    }

}
