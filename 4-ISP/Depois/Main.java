interface Trabalhador {
    void trabalhar();
}

interface Motorista {
    void dirigir();
}

class Programador implements Trabalhador {
    public void trabalhar() {
        System.out.println("Programando...");
    }
}

class Caminhoneiro implements Trabalhador, Motorista {
    public void trabalhar() {
        System.out.println("Transportando cargas...");
    }

    public void dirigir() {
        System.out.println("Dirigindo caminhão...");
    }
}

public class Main {
    public static void main(String[] args) {
        Trabalhador t1 = new Programador();
        Trabalhador t2 = new Caminhoneiro();
        Motorista m = new Caminhoneiro();

        t1.trabalhar();
        t2.trabalhar();
        m.dirigir();
    }
}