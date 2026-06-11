package aula7_att6;

public class Aluno {
    String nome;
    int matricula;
    double nota1;
    double nota2;
    public Aluno(String nome, int matricula, double nota1, double nota2) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    void calcularMedia() {
        double media = (nota1 + nota2) / 2;
        System.out.println("Média do aluno " + nome + ": " + media);
    }
    void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
    }
}
