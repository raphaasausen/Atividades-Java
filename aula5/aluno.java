package aula5;

public class aluno {

    String nome;
    int idade;
    String cpf;
    Float altura;
    Float peso;

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    void cantar() {
        System.out.println(nome + " está cantando!");
    }

    //Explicação do construtor: 
    // O construtor é um método especial que é chamado quando um objeto é criado. 
    // Ele tem o mesmo nome da classe e não tem um tipo de retorno. 
    // O construtor é usado para inicializar os atributos do objeto com valores padrão ou valores fornecidos pelo usuário. 
    // No exemplo acima, o construtor define o nome como "Lucas" e a idade como 17 
    // quando um novo objeto do tipo aluno é criado.

    public aluno() {
        this.nome = "Raphael";
        this.idade = 17;
        this.cpf = "050.741.130.75";
        this.altura = 1.75f;
        this.peso = 70.5f;
    }

    public static void main(String[] args) {
        aluno a1 = new aluno();

        System.out.println("Nome: " + a1.getNome());
        System.out.println("Idade: " + a1.getIdade());
    }
}