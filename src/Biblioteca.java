import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> acervo;
    private ArrayList<Usuario> usuario;

    public Biblioteca() {
        acervo = new ArrayList<>();
        usuario = new ArrayList<>();
    }

    public void registrarLivro(Livro livro) {
        this.acervo.add(livro);
    }

    public void listaLivrosDoAcervo() {
        for (Livro livro : this.acervo) {
            System.out.println(livro.getTitulo() + " - " + livro.getAutor());
        }
    }


    public Livro buscarLivroPorTitulo(String titulo) throws LivroNaoEncontradoException {
        for (Livro livro : this.acervo) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        throw new LivroNaoEncontradoException("livro nao encontrado Exception");
    }

    public void livrosPorStatus(String statusDesejado) {

        for (Livro livro : this.acervo) {
            if (livro.getStatus().equalsIgnoreCase(statusDesejado)) {
                System.out.println(livro.getTitulo() + " - " + livro.getAutor());
            }
        }
    }
    void emprestarLivroParaUsuario(Livro livro, Usuario usuario) throws LivroIndisponivelException {
        if (livro.getEmprestar()) {
            throw new LivroIndisponivelException("Livro indisponível Exception.");
        }

        livro.setEmprestar(true);
        usuario.getLivrosEmprestados().add(livro);
        System.out.println("Livro emprestado com sucesso para " + usuario.getNome());
    }



    public void devolverLivroDeusuario(Livro livro, Usuario usuario)  throws LivroNaoEmprestadoException{
        if (!livro.getEmprestar()) {
            throw new LivroNaoEmprestadoException("Livro nao emprestado Exception.");
        }
        livro.devolverLivro();
        usuario.getLivrosEmprestados().remove(livro);
        System.out.println("devolvido com sucesso");
    }

    public void cadastrarUsuario(Usuario usuario)  {
        this.usuario.add(usuario);
        System.out.println("confirmado");
    }


    public Usuario buscarUsuarioPorCpf(String cpf)  throws UsuarioNaoEncontradoException {
        for (Usuario usuario : this.usuario) {
            usuario.getCpf();
            if (usuario.getCpf() == cpf) {
                return usuario;
            }
        }
        throw new UsuarioNaoEncontradoException("usuario nao encontrado Exception");
    }

    public void emprestarLivroPorCpf(String tituloLivro, String usuarioCpf)  throws Exception {
        var livroEncontrado = buscarLivroPorTitulo(tituloLivro);
        var usuarioEncontrado = buscarUsuarioPorCpf(usuarioCpf);
        emprestarLivroParaUsuario(livroEncontrado, usuarioEncontrado);
    }
}






