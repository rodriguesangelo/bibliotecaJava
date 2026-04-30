public class Main {
    static void main() {
        System.out.println("Teste Usuario método login:");
        Usuario user = new Usuario("senha123","2510374","usuario@gmail.com","User");
        System.out.println(user.login("2510374","senha1234"));

        System.out.println("");
        System.out.println("Teste Usuário não cadastrado método cadastrar");
        UsuarioNC naoCadastrado= new UsuarioNC();
        Usuario meuUser = naoCadastrado.cadastrar("senha","2510374","meu@gmail.com","alex");
        System.out.println(meuUser.login("2510374","senha"));
    }
}
