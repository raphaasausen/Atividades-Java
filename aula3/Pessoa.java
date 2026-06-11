package aula3;

public class Pessoa {
    String nome;
    int idade;
    int cpf;
    String nacionalidade;
    String profissao;
    Float peso;

    public static void main(String[] args) {

        Pessoa p1 = new Pessoa();
        p1.nome = "Raphael";
        p1.idade = 25;
        p1.cpf = 123456789;
        p1.nacionalidade = "Brasileiro";
        p1.profissao = "Programador";
        p1.peso = 60.5f;

        System.out.println("Nome: " + p1.nome);
        System.out.println("Idade: " + p1.idade);
        System.out.println("CPF: " + p1.cpf);
        System.out.println("Nacionalidade: " + p1.nacionalidade);
        System.out.println("Profissão: " + p1.profissao);
        System.out.println("Peso: " + p1.peso);
        System.out.println();

        p1.apresentar(); // chama a função
    }

    public void apresentar() {
        System.out.println("Olá, meu nome é " + nome + ", tenho " + idade + " anos, sou " + nacionalidade
                + " e trabalho como " + profissao + ".");
    }

}