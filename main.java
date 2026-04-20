/*A main monta o fluxo de cadastro de livro e notificação das universidades */

class Main{
    public static void main(String[] args) {

        AcessoInterface admin = new UsuarioProxy("Joaquim", "joaquim@ua.pt", "123456789", true);

        if(admin.realizarOperacao()) {
            System.out.println("Operacao permitida");
        
            // uma unica instancia da biblioteca é criada
            Biblioteca biblioteca = Biblioteca.getInstance();

            // factory é instanciado para criação dos objetos (livros)
            LivroFactory factory = new LivroFactory();
            Livro livro1 = factory.Cadastrar("O Senhor dos Anéis", "J.R.R. Tolkien", "Fantasia", 1954, 1216);
            Livro livro2 = factory.Cadastrar("1984", "George Orwell", "Distopia", 1949, 328);

            // universidades são criadas e se tornam observadoras da biblioteca
            Universidades universidade1 = new Universidades("Universidade de São Paulo");
            Universidades universidade2 = new Universidades("Universidade Federal do Rio de Janeiro");

            biblioteca.addObserver(universidade1);
            biblioteca.addObserver(universidade2);

            // livros são adicionados à biblioteca, o que aciona as notificações para as universidades  
            biblioteca.adicionarLivro(livro1);
            biblioteca.adicionarLivro(livro2);

            biblioteca.setSortStrategy(new OrdenarAnoPublicacao());

            System.out.println("Livros cadastrados: " + biblioteca.getLivros());

        }
        else {
            System.out.println("Operacao nao permitida");
        }
    }
}