package aula3;

public class Raphael {
    String nome;
    int idade;

    void cantar() {
        System.out.println("");
        System.out.println(nome + " está cantando...");
    }

    public static void main(String[] args) {
        Raphael p1 = new Raphael();
        p1.nome = "Raphael";
        p1.cantar(); // chama a função
    }
}