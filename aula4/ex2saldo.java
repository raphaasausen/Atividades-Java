package aula4;

public class ex2saldo {
    float saldo = 100;
    float saldoReajustado;
    void reajuste(){
        saldoReajustado = saldo * 1.01f;
        System.out.println("\nO saldo atual é: " + saldo);
        System.out.println("O saldo reajustado é: " + saldoReajustado);
    }
    public static void main(String[] args) {
        ex2saldo s = new ex2saldo();
        s.reajuste();
    }
}
