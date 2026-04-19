/*A classe LivroFactory é uma criadora de objetos, centraliza a criacao dos livros, para não ter que ser instanciado na main sempre que for adicionar um livro na bilbioteca. */

class LivroFactory{
    
    public Livro Cadastrar(String titulo, String autor, String genero, int anoPublicacao, int quantidadePaginas){
       Livro livro = new Livro(titulo, autor, genero, anoPublicacao, quantidadePaginas);
       livro.getExemplares().add(new Exemplar(1));
       return livro;
    }
}