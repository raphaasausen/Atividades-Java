package aula7_att2;

public class Main {
    public static void main(String[] args) {
        Retangulo retangulo1 = new Retangulo(5.0, 3.0);
        System.out.println("Área do retângulo: " + retangulo1.calcularArea());
        System.out.println("Perímetro do retângulo: " + retangulo1.calcularPerimetro());
    }
}