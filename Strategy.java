/*A classe SortStrategy implementa o padrão estrategia para a ordenacao da lista de livros, os tipos de ordenacao implementam a interface e sobrescrevem o método de ordenar */

import java.util.Comparator;

interface SortStrategy{
    public void Ordenar(List<Livro> livros);
}

class OrdenarTitulo implements SortStrategy {
    public void Ordenar(List<Livro> livros) {
        livros.sort(new Comparator<Livro>() {
            public int compare(Livro l1, Livro l2) {
                return l1.getTitulo().compareTo(l2.getTitulo());
            }
        });
    }
}

class OrdenarAnoPublicacao implements SortStrategy {
    public void Ordenar(List<Livro> livros) {
        livros.sort(new Comparator<Livro>() {
            public int compare(Livro l1, Livro l2) {
                // Ordem crescente (do mais antigo para o mais novo)
                return Integer.compare(l1.getAnoPublicacao(), l2.getAnoPublicacao());
            }
        });
    }
}
