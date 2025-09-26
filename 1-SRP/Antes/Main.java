class Usuario {
    public void salvarUsuario(String nome) {
        System.out.println("Salvando usuário: " + nome);
    }

    public void enviarEmail(String nome) {
        System.out.println("Enviando email de boas-vindas para: " + nome);
    }
}

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario();
        usuario.salvarUsuario("Maria");
        usuario.enviarEmail("Maria");
    }
}