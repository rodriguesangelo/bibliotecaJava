public class Usuario {
    public String senha;
    public String matricula;
    public String email;
    public String nome;

    Usuario(String senha, String matricula, String email, String nome){
        this.senha = senha;
        this.matricula = matricula;
        this.email = email;
        this.nome = nome;
    }

    //método login
    //verificado e funcionando
    public boolean login(String matricula,String senha){
        if(this.matricula == matricula && this.senha == senha){
            return true;
        }
        return false;
    }

    //método cadastrar
    /*Dúvida: Quando um usuário quer fazer um cadastro, significa que ele quer criar uma conta como usuário.
     Porém quando eu coloco o metodo cadastro dentro da classe Usuario, eu estou restringindo o ato de criar
     uma conta a um usuário que já tem conta, ou seja, o meu metodo cadastro nao estaria cumprindo o seu papel
     principal que é de ser um metodo voltado para quem ainda nao tem conta.
              Por conta disso, criei uma classe chamada UsuarioNC ( Usuário Não Cadastrado), uma classe na qual
     estão inseridos todos os usuário que ainda não possuem conta, mas desejam criar uma, e coloquei o metodo
     de cadastro la.

    public Usuario cadastrar(String senha, String matricula, String email, String nome){
        Usuario novoUsuario = new Usuario(senha,matricula,email,nome);
        return novoUsuario;
    }
    */

    //método exibir perfil
    public void visualizarPerfil(){
        System.out.println("Perfil :");
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Email: " + email);
    }

    public String receberNotificacao(String notifcacaoRecebida){
        return notifcacaoRecebida;
    }

}
