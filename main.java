/*A main monta o fluxo de cadastro de livro e notificação das universidades */

class Main{
    public static void main(String[] args) {

        AcessoInterface admin = new UsuarioProxy("Joaquim", "joaquim@ua.pt", "123456789", true);

        if(admin.realizarOperacao()) {
            System.out.println("Operacao permitida");
        
            BibliotecaFachada biblioteca = new BibliotecaFachada();

            Universidades universidade1 = new Universidades("Universidade de São Paulo");
            Universidades universidade2 = new Universidades("Universidade Federal do Rio de Janeiro");
            Universidades universidade3 = new Universidades("Universidade Federal do Rio Grande do Sul");
            
            // universidades são criadas e se tornam observadoras da biblioteca
            UniversidadeAntiga universidadeAntiga = new UniversidadeAntiga("Universidade Antiga de Coimbra");
            AdaptadorUniversidade adaptadorUniversidade = new AdaptadorUniversidade(universidadeAntiga);

            biblioteca.adicionarObservador(universidade1);
            biblioteca.adicionarObservador(universidade2);
            biblioteca.adicionarObservador(universidade3);
            biblioteca.adicionarObservador(adaptadorUniversidade);

            biblioteca.escolherEstrategia(new OrdenarAnoPublicacao());

            biblioteca.adicionar("O Senhor dos Anéis", "J.R.R. Tolkien", "Fantasia", 1954, 1216);
            biblioteca.adicionarDecorado("1984", "George Orwell", "Distopia", 1949, 328);

            System.out.println("Livros cadastrados: " + biblioteca.listarLivros());

        }
        else {
            System.out.println("Operacao nao permitida");
        }
    }
}