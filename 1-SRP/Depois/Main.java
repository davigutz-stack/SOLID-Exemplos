class UsuarioRepository {
    public void salvarUsuario(String nome) {
        System.out.println("Salvando usuário: " + nome);
    }
}

class EmailService {
    public void enviarEmail(String nome) {
        System.out.println("Enviando email de boas-vindas para: " + nome);
    }
}

public class Main {
    public static void main(String[] args) {
        UsuarioRepository repo = new UsuarioRepository();
        EmailService email = new EmailService();

        repo.salvarUsuario("Maria");
        email.enviarEmail("Maria");
    }
}