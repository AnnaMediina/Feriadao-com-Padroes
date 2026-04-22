/*A classe Adaptador faz com que uma universidade que não implementa o padrão Observer com o update, seja notificada quando um livro for adicionado ou removido na biblioteca. */

class AdaptadorUniversidade implements Observer{

    private UniversidadeAntiga universidadeAntiga;

    public AdaptadorUniversidade(UniversidadeAntiga universidadeAntiga){
        this.universidadeAntiga = universidadeAntiga;
    }

    public void update(Livro livro, String acao){
        universidadeAntiga.notificar(livro, acao);
    }
}