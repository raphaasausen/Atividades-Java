package aula4;

public class ex4comparacao {
    public static void main(String[] args) {
        float n1;
        float n2;

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        n1 = scanner.nextFloat();

        System.out.println("Digite o segundo número: ");
        n2 = scanner.nextFloat();

        scanner.close();
        if (n1 > n2) {
            System.out.println("O número" + n1 + " é maior que o " + n2 + ".");
        } else if (n2 > n1) {
            System.out.println("O número" + n2 + " é maior que o " + n1 + ".");
        } else {
            System.out.println("Os números" + n1 + " e " + n2 + " são iguais.");
        }
    }
}