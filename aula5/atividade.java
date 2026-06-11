package aula5;

public class atividade {
    String nome;
    int idade;
    String cpf;
    Float altura;
    Float peso;
    String nacionalidade;
    String endereco;
    String turma;
    String materia;

    public atividade() {
        this.nome = "Raphael";
        this.idade = 17;
        this.cpf = "050.741.130.75";
        this.altura = 1.75f;
        this.peso = 70.5f;
        this.nacionalidade = "Brasileiro";
        this.endereco = "Rua das Flores, 123";
        this.turma = "1º Ano";
        this.materia = "Orientação a Objetos";
    }

    void Intervalo() {
        System.out.println("\n" + nome + " da turma " + turma + " está no intervalo!");
    }

    void Farmando() {
        System.out.println("\n" + nome + " da turma " + turma + " está farmando AURA na aula de " + materia + "!");
    }

    void estudar() {
        System.out.println("\n" + nome + " da turma " + turma + " está estudando a matéria de " + materia + "!");
    }

    void fazerProva() {
        System.out.println("\n" + nome + " da turma " + turma + " está fazendo a prova de " + materia + "!");
    }

    void fazerTrabalho() {
        System.out.println("\n" + nome + " da turma " + turma + " está fazendo o trabalho de " + materia + "!");
    }

    void voltandoParaCasa() {
        System.out.println("\n" + nome + " da turma " + turma + " está voltando para sua casa na rua " + endereco + "!");
    }

    void indoParaEscola() {
        System.out.println("\n" + nome + " da turma " + turma + " está indo para a escola e acabou de sair de casa na rua " + endereco + "!");
    }

    public static void main(String[] args) {
        atividade a1 = new atividade();
        atividade a2 = new atividade();
        a1.estudar();
        a1.fazerProva();
        a1.Intervalo();
        a1.Farmando();
        a1.fazerTrabalho();
        a1.voltandoParaCasa();
        a1.indoParaEscola();

        a2.estudar();
        a2.fazerProva();
        a2.Intervalo();
        a2.Farmando();
        a2.fazerTrabalho();
        a2.voltandoParaCasa();
        a2.indoParaEscola();
    }
}