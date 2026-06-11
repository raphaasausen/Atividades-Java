package aula3;

public class conta {
    int numero;
    String titular;
    Double saldo;
    Double limite;

    conta() {
        System.out.println("Construtor da classe conta foi chamado!");
    }

    void sacar(Double quantidade) {
        double novoSaldo = this.saldo - quantidade;
        this.saldo = novoSaldo;
    }

    public static void main(String[] args) {
        conta c1 = new conta();
        c1.numero = 1234;
        c1.titular = "Raphael";
        c1.saldo = 1000.0;
        c1.limite = 500.0;

        System.out.println("Número da conta: " + c1.numero);
        System.out.println("Titular da conta: " + c1.titular);
        System.out.println("Saldo da conta: " + c1.saldo);
        System.out.println("Limite da conta: " + c1.limite);

        c1.sacar(400.0);
        System.out.println("Saldo após saque: " + c1.saldo);
    }
}