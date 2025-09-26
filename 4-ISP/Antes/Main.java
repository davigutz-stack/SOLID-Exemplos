interface Trabalhador {
    void trabalhar();
    void dirigir();
}

class Programador implements Trabalhador {
    public void trabalhar() {
        System.out.println("Programando...");
    }

    public void dirigir() { 
        // Não faz sentido para um programador
    }
}

public class Main {
    public static void main(String[] args) {
        Trabalhador t = new Programador();
        t.trabalhar();
    }
}