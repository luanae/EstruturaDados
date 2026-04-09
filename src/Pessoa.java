import java.util.Scanner;

public class Pessoa {

    // atributos do elemento
    public String nome;
    public int idade;
    public String profissao;

    // cria o objeto
    public Pessoa(String nome, int idade, String profissao){
        this.nome = nome;
        this.idade = idade;
        this.profissao = profissao;
    }

    // le os dados do usuario e retorna o elemento preenchido
    public static Pessoa addPessoa(Scanner sc){
        System.out.println("Nome: ");
        String nome = sc.next();
        sc.nextLine();
        System.out.println("Idade: ");
        int idade = sc.nextInt();
        sc.nextLine();
        System.out.println("Profissão: ");
        String profissao = sc.nextLine();
        return new Pessoa(nome, idade, profissao);
    }

    // Define como a pessoa será exibida no console
    @Override
    public String toString(){
        return "Nome: " + this.nome + ", Idade: " + this.idade + ", Profissão: " + this.profissao;
    }

}
