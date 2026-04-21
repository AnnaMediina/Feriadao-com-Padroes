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

    public void adicionarDecorado(String titulo, String autor, String genero, int anoPublicacao, int quantidadePaginas){
        Livro novoLivro = new Decorado(factory.Cadastrar(titulo, autor, genero, anoPublicacao, quantidadePaginas));
        biblioteca.adicionarLivro(novoLivro);
    }

    // recebe tipo Observer para adicionar tanto Universidades quanto Adaptadores
    public void adicionarObservador(Observer universidade){
        biblioteca.addObserver(universidade);
    }

    public void remover(Livro livro){
        biblioteca.removerLivro(livro);
    }
    
    public void escolherEstrategia(SortStrategy estrategia){
        biblioteca.setSortStrategy(estrategia);
    }

    public List<Livro> listarLivros(){
        return biblioteca.getLivros();
    }
}
