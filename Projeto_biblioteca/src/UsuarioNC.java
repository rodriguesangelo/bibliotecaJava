//Esta classe representa usuários ainda não cadastrados e que precisam realizar cadastro
public class UsuarioNC {
    public Usuario cadastrar(String senha, String matricula, String email, String nome){
        Usuario novoUsuario = new Usuario(senha,matricula,email,nome);
        return novoUsuario;
    }
}
