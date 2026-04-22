/*A main monta o fluxo de cadastro de livro e notificação das universidades */

class Main{
    public static void main(String[] args) {

        // simula o login de um usuário, se for admin ele pode realizar realizar as operações, caso contrário, não (para testes: mudar o último parâmetro para false).
        AcessoInterface admin = new UsuarioProxy("Joaquim", "joaquim@ua.pt", "123456789", true);

        if(admin.realizarOperacao()) {
            System.out.println("Operação permitida!");
        
            // instancia a fachada, com os métodos simples
            BibliotecaFachada biblioteca = new BibliotecaFachada();

            //cria as universidades
            Universidades universidade1 = new Universidades("Universidade de São Paulo");
            Universidades universidade2 = new Universidades("Universidade Federal do Rio de Janeiro");
            Universidades universidade3 = new Universidades("Universidade Federal do Rio Grande do Sul");
            UniversidadeAntiga universidadeAntiga = new UniversidadeAntiga("Universidade Federal do Paraná");
            AdaptadorUniversidade adaptadorUniversidade = new AdaptadorUniversidade(universidadeAntiga);

            // adiciona as universidades como observadoras da biblioteca, para receberem as notificações
            biblioteca.adicionarObservador(universidade1);
            biblioteca.adicionarObservador(universidade2);
            biblioteca.adicionarObservador(universidade3);
            biblioteca.adicionarObservador(adaptadorUniversidade);

            // escolhe a estrategia de ordenação
            biblioteca.escolherEstrategia(new OrdenarAnoPublicacao());

            // adiciona os livros, e essa função na fachada faz o uso do factory para a criação dos livros, sem que o usuário precise se preocupar com todos os passos
            biblioteca.adicionar("O Senhor dos Anéis", "J.R.R. Tolkien", "Fantasia", 1954, 1216);
            biblioteca.adicionarDecorado("A culpa é das estrelas", "John Green", "Romance", 2012, 286);

            //lista dos livros cadastrados
            System.out.println("Livros cadastrados: " + biblioteca.listarLivros());

        }
        else {
            System.out.println("Operação não permitida! Por favor, entre em contato com um admin.");
        }
    }
}