package aula1;
public class Celular {
    String modelo;
    String formato;
    String cor;
     String TipoMaterial;
    double largura, comprimento, espessura;
     int ID = 0;

    // LISTA DE MÉTODOS

    void ligar() {
        System.out.println("\nCelular ligando...");
    }

    void desligar() {
        System.out.println("Celular desligando...");
    }
    void separacao(){
        System.out.println("=============================");
    }

    void statusCelular() {
        System.out.println("DADOS DO CELULAR\n");

        System.out.println("Modelo: " + modelo);
        System.out.println("Formato: " + formato);
        System.out.println("Cor: " + cor);
        System.out.println("TipoMaterial: " + TipoMaterial);
        System.out.println("Largura: " + largura + " cm");
        System.out.println("Comprimento: " + comprimento + " cm");
        System.out.println("Espessura: " + espessura + " cm");
        System.out.println("ID: " + ID);
    }

    public static void main(String[] args) {
        Celular iphone = new Celular();
        iphone.modelo = "Iphone 12";
        iphone.formato = "Retangular";
        iphone.cor = "Verde";
        iphone.TipoMaterial = "Aluminio";
        iphone.largura = 7.15;
        iphone.comprimento = 14.67;
        iphone.espessura = 0.74;
        iphone.ID = 1;
        iphone.ligar();
        System.out.println();
        iphone.statusCelular();
        System.out.println();
        iphone.desligar();
        System.out.println();
        iphone.separacao();
        

        Celular samsung = new Celular();

        samsung.modelo = "Samsung A54";
        samsung.cor = "Preto";
        samsung.formato = "Retangular";
        samsung.TipoMaterial = "Plástico";
        samsung.largura = 7.7;
        samsung.comprimento = 15.8;
        samsung.espessura = 0.82;
        samsung.ID = 2;
        samsung.ligar();
        System.out.println();
        samsung.statusCelular();
        System.out.println();
        samsung.desligar();
        System.out.println();
        samsung.separacao();
    }
}