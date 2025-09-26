interface Relatorio {
    void gerar();
}

class RelatorioPDF implements Relatorio {
    public void gerar() {
        System.out.println("Gerando relatório em PDF...");
    }
}

class RelatorioCSV implements Relatorio {
    public void gerar() {
        System.out.println("Gerando relatório em CSV...");
    }
}

public class Main {
    public static void main(String[] args) {
        Relatorio r1 = new RelatorioPDF();
        Relatorio r2 = new RelatorioCSV();

        r1.gerar();
        r2.gerar();
    }
}