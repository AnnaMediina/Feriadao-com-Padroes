/*A classe universidades, representa as universidades que receberão as notificações, implementam o método update da interface Observer do padrão Observer */

class Universidades implements Observer{
    private String nomeUniversidade;

    public Universidades(String nome){
        this.nomeUniversidade = nome;
    }

    public void update(Livro livro, String acao){

        String nomeLivro = livro.getTitulo();
        String nomeAutor = livro.getAutor();

        System.out.println("Universidade " + nomeUniversidade + " recebeu a notificação: " + acao + " - " + nomeLivro + " por " + nomeAutor);
    }
}