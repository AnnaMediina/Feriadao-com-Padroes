/*A classe livro tem todos os atributos necessarios para representar o livro e seus exemplares */

class Livro{
    private String titulo;
    private String autor;
    private String genero;
    private int anoPublicacao;
    private int quantidadePaginas;

    public Livro(String titulo, String autor, String genero, int anoPublicacao, int quantidadePaginas){
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.anoPublicacao = anoPublicacao;
        this.quantidadePaginas = quantidadePaginas;
    }

    public String getTitulo(){
        return titulo;
    }

    public String getAutor(){
        return autor;
    }

    public String getGenero(){
        return genero;
    }

    public int getAnoPublicacao(){
        return anoPublicacao;
    }

    public int getQuantidadePaginas(){
        return quantidadePaginas;
    }
    
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }

    public void setAnoPublicacao(int anoPublicacao){
        this.anoPublicacao = anoPublicacao;
    }

    public void setQuantidadePaginas(int quantidadePaginas){
        this.quantidadePaginas = quantidadePaginas;
    }

    public String toString(){
        return getTitulo();
    }
}