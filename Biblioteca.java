/*A classe biblioteca é um singleton, ja que existe apenas uma instancia dela.
Ela é o sujeito, entao herda da classe Subject, que implementa o padrao observer
A biblioteca é observada por varias universidades, que sao notificadas sempre que um livro foi adicionado ou removido.
*/

import java.util.List;

class Biblioteca extends Subject{

    private static Biblioteca instance;

    //biblioteca é composta por vários livros
    private List<Livro> livros = new ArrayList<Livro>();

    //construtor privado, para garantir que a classe não possa ser instanciada de fora (singleton)
    private Biblioteca(){
    }

    public static Biblioteca getInstance(){
        if (instance == null) {
            instance = new Biblioteca();
        }
        return instance;
    }

    //MÉTODOS DA CLASSE ==========================================================================

    public void adicionarLivro(Livro livro){
        livros.add(livro);
        notificarObservadores(livro, "Livro adicionado");
    }

    public void adicionarExemplar(Livro livro, Exemplar exemplar){
        livro.getExemplares().add(exemplar);
        notificarObservadores(livro, "Exemplar adicionado");
    }

    public void removerLivro(Livro livro){
        livros.remove(livro);
        notificarObservadores(livro, "Livro removido");
    }

    public void removerExemplar(Livro livro, Exemplar exemplar){
        livro.getExemplares().remove(exemplar);
        notificarObservadores(livro, "Exemplar removido");
    }
}