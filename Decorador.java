abstract class DecoradorLivros extends Livro{

    private Livro livroDecorado;

    public DecoradorLivros(Livro livro) {
        super(livro.getTitulo(), livro.getAutor(), livro.getGenero(), livro.getAnoPublicacao(), livro.getQuantidadePaginas());
        this.livroDecorado = livro;
    }
}

class Decorado extends DecoradorLivros{

    public Decorado(Livro livro) {
        super(livro);
    }

    public String getTitulo(){
        return "Titulo: " + super.getTitulo() +  " com decoração";
    }
}