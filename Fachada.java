/*A classe fachada simplifica os métodos da biblioteca, como adicionar ou remover livros e observadores. */

class BibliotecaFachada{

    private Biblioteca biblioteca;
    private LivroFactory factory;

    public BibliotecaFachada(){
        this.biblioteca = Biblioteca.getInstance();
        this.factory = new LivroFactory();
    }

    public void adicionar(String titulo, String autor, String genero, int anoPublicacao, int quantidadePaginas){
        Livro novoLivro = factory.Cadastrar(titulo, autor, genero, anoPublicacao, quantidadePaginas);
        biblioteca.adicionarLivro(novoLivro);
    }

    // se o usuário quiser decorar o livro, ele pode usar esse método para adicionar um livro decorado, sem precisar se preocupar com a criação do livro e do decorador
    public void adicionarDecorado(String titulo, String autor, String genero, int anoPublicacao, int quantidadePaginas){
        Livro novoLivro = new Decorado(factory.Cadastrar(titulo, autor, genero, anoPublicacao, quantidadePaginas));
        biblioteca.adicionarLivro(novoLivro);
    }

    public void remover(Livro livro){
        biblioteca.removerLivro(livro);
    }

    // recebe tipo Observer para adicionar tanto Universidades quanto Adaptadores
    public void adicionarObservador(Observer universidade){
        biblioteca.addObserver(universidade);
    }

    public void escolherEstrategia(SortStrategy estrategia){
        biblioteca.setSortStrategy(estrategia);
    }

    public List<Livro> listarLivros(){
        return biblioteca.getLivros();
    }

}
