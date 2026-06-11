package aula6;

public class TestePessoa {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        // p1.setnome("Maria");
        p1.setNome("Raphaeel");
        p1.setSobrenome("Santos");
        p1.setIdade(20);

        System.out.println("Bem-vindo " + p1.getNome() + " " + p1.getSobrenome() + " " + p1.getIdade());
    }
}
