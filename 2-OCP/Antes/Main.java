class Relatorio {
    public void gerar(String tipo) {
        if (tipo.equals("PDF")) {
            System.out.println("Gerando relatório em PDF...");
        } else if (tipo.equals("CSV")) {
            System.out.println("Gerando relatório em CSV...");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Relatorio r = new Relatorio();
        r.gerar("PDF");
    }
}