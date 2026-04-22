/*O Proxy faz as verificações de acesso ao sistema, caso o operador seja admin, ele realiza a operação*/

interface AcessoInterface{

    public boolean realizarOperacao();
}

// ação realizada se o usuário tiver acesso
class AcaoReal implements AcessoInterface{
    public boolean realizarOperacao(){
        // System.out.println("Operacao Permitida!");
        return true;
    }
}
class UsuarioProxy implements AcessoInterface{
    public String nome;
    public String email;
    public String telefone;
    public boolean admin;

    private AcaoReal base;

    public UsuarioProxy(String nome, String email, String telefone, boolean admin){
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.admin = admin;
        this.base = new AcaoReal();
    }

    public boolean realizarOperacao(){
        if(this.admin == true){
            base.realizarOperacao();
            return true;
        }
        else{
            return false;
        }
    }
}