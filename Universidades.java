/*A classe universidades, representa as universidades que receberão as notificações, implementam o método update da interface Observer do padrão Observer */

class Universidades implements Observer{
    private String nomeUniversidade;

    public Universidades(String nome){
        this.nomeUniversidade = nome;
    }

    public void update(Livro livro, String acao){
        System.out.println(this.nomeUniversidade + " recebeu a notificação: " + acao);
    }
}

/*A classe universidade antiga implementa um método diferente de notificar, já que não usa o Observer, então ela recebe a notificação por conta do adaptador*/

class UniversidadeAntiga{

    private String nomeUniversidade;

    public UniversidadeAntiga(String nome){
        this.nomeUniversidade = nome;
    }

    public void notificar(Livro livro, String acao){
        System.out.println(this.nomeUniversidade + " recebeu a notificação: " + acao);
    }
}