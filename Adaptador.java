class AdaptadorUniversidade implements Observer{

    private UniversidadeAntiga universidadeAntiga;

    public AdaptadorUniversidade(UniversidadeAntiga universidadeAntiga){
        this.universidadeAntiga = universidadeAntiga;
    }

    public void update(Livro livro, String acao){
        universidadeAntiga.notificar(livro, acao);
    }
}