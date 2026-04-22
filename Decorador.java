/*A classe decorador adiciona uma informação extra ao livro, sem ter que alterar a classe Livro */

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

    // Sobrescreve o método getTitulo para adicionar a informação de que o livro é decorado
    public String getTitulo(){
        return super.getTitulo() +  " com decoração";
    }
}