interface Database {
    void salvar(String dado);
}

class MySQLDatabase implements Database {
    public void salvar(String dado) {
        System.out.println("Salvando no MySQL: " + dado);
    }
}

class MongoDBDatabase implements Database {
    public void salvar(String dado) {
        System.out.println("Salvando no MongoDB: " + dado);
    }
}

class UsuarioService {
    private Database db;

    public UsuarioService(Database db) {
        this.db = db;
    }

    public void salvarUsuario(String nome) {
        db.salvar(nome);
    }
}

public class Main {
    public static void main(String[] args) {
        Database mysql = new MySQLDatabase();
        Database mongo = new MongoDBDatabase();

        UsuarioService service1 = new UsuarioService(mysql);
        UsuarioService service2 = new UsuarioService(mongo);

        service1.salvarUsuario("Maria");
        service2.salvarUsuario("João");
    }
}