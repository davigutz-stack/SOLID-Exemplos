interface Ave { }

interface AveVoadora extends Ave {
    void voar();
}

class Pato implements AveVoadora {
    public void voar() {
        System.out.println("Pato voando...");
    }
}

class Pinguim implements Ave {
    public void nadar() {
        System.out.println("Pinguim nadando...");
    }
}

public class Main {
    public static void main(String[] args) {
        AveVoadora pato = new Pato();
        pato.voar();

        Pinguim p = new Pinguim();
        p.nadar();
    }
}