class MySQLDatabase {
    public void salvar(String dado) {
        System.out.println("Salvando no MySQL: " + dado);
    }
}

class UsuarioService {
    private MySQLDatabase db = new MySQLDatabase();

    public void salvarUsuario(String nome) {
        db.salvar(nome);
    }
}

public class Main {
    public static void main(String[] args) {
        UsuarioService service = new UsuarioService();
        service.salvarUsuario("Maria");
    }
}