class Ave {
    public void voar() {
        System.out.println("Voando...");
    }
}

class Pinguim extends Ave {
    @Override
    public void voar() {
        throw new UnsupportedOperationException("Pinguins não voam!");
    }
}

public class Main {
    public static void main(String[] args) {
        Ave ave = new Pinguim(); // Problema aqui
        ave.voar();
    }
}