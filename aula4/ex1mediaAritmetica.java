package aula4;

public class ex1mediaAritmetica {
    float nota1 = 7;
    float nota2 = 8;
    float nota3 = 9;
    float nota4 = 4;
    float nota5 = 5;
    float nota6 = 6;
    float media1;
    float media2;
    float mediaFinal;

    void calcularMedia1() {
        media1 = (nota1 + nota2 + nota3) / 3;
        System.out.println("\nA média aritmética é: " + media1);
    }

    void calcularMedia2() {
        media2 = (nota4 + nota5 + nota6) / 3;
        System.out.println("A média aritmética é: " + media2);
    }

    void calcularMediaFinal() {
        mediaFinal = (media1 + media2) / 2;
        System.out.println("A média aritmética final é: " + mediaFinal);
    }

    public static void main(String[] args) {
        ex1mediaAritmetica m1 = new ex1mediaAritmetica();
        m1.calcularMedia1();
        m1.calcularMedia2();
        m1.calcularMediaFinal();
    }
}
