/*A classe universidades, representa as universidades que receberão as notificações, implementam o método update da interface Observer do padrão Observer */

class Universidades implements Observer{
    private String nomeUniversidade;

    public Universidades(String nome){
        this.nomeUniversidade = nome;
    }

    public void update(Livro livro, String acao){
        System.out.println("Universidade " + nomeUniversidade + " recebeu a notificação: " + acao);
    }
}

class UniversidadeAntiga{

    private String nomeUniversidade;

    public UniversidadeAntiga(String nome){
        this.nomeUniversidade = nome;
    }

    public void notificar(Livro livro, String acao){
        System.out.println("Universidade Antiga " + nomeUniversidade + " recebeu a notificação: " + acao);
    }
}