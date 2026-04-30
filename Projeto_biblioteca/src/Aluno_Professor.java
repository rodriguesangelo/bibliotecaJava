public class Aluno_Professor extends Usuario{


    Aluno_Professor(String senha, String matricula, String email, String nome){
        super(senha,matricula,email,nome);
    }

    public boolean enviarNotificacao(String notificacaoEnviada, Usuario usuario){
        usuario.receberNotificacao(notificacaoEnviada);
        
    }

}
