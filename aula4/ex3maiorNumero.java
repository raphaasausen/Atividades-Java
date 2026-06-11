package aula4;

public class ex3maiorNumero {
    public static void main(String[] args) {
        Float n1;
        Float n2;

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        n1 = scanner.nextFloat();

        System.out.println("Digite o segundo número: ");
        n2 = scanner.nextFloat();

        scanner.close();
        if (n1 > n2) {
            System.out.println("O maior número é: " + n1);
        } else if (n2 > n1) {
            System.out.println("O maior número é: " + n2);
        } else {
            System.out.println("Os números são iguais.");
        }
    }

}
