public class Livro {
    private String titulo;
    private String autor;
    private Boolean emprestar;

    public Livro(String titulo, String autor, Boolean emprestar) {
        this.titulo = titulo;
        this.autor = autor;
        this.emprestar = emprestar;
    }

    public void emprestarLivro() {
        if (!this.emprestar) {
            this.emprestar = true;
            System.out.println("Livro emprestado com sucesso!");
        } else {
            System.out.println("O livro já está emprestado e não pode ser emprestado novamente.");
        }
    }

    public void devolverLivro() {
        this.emprestar = false;
        System.out.println("Livro devolvido com sucesso!");
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Status: " + getStatus());
    }


    public String getStatus() {
        return this.emprestar ? "Emprestado" : "Disponivel";
    }


    public String getAutor() {
        return autor;
    }

    public String getTitulo() { return titulo; }

    public Boolean getEmprestar() {
        return emprestar;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setEmprestar(Boolean emprestar) {
        this.emprestar = emprestar;
    }
}
