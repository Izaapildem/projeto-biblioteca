
public class Main {
    public static void main(String[] args) {

        var crepusculo = new Livro("Crepúsculo", "Stephenie Meyer", false);
        var feijoada = new Livro("feijao", "joao tropeiro", true);

        var izodoro = new Usuario("izodoro", "9876611133-2");



        var biblioteca = new Biblioteca();
        biblioteca.registrarLivro(feijoada);
        biblioteca.cadastrarUsuario(izodoro);
        biblioteca.emprestarLivroParaUsuario(crepusculo,izodoro);
        izodoro.exibirInformacoes();
        biblioteca.registrarLivro(feijoada);
        biblioteca.registrarLivro(crepusculo);
        biblioteca.listaLivrosDoAcervo();
        biblioteca.buscarLivroPorTitulo("feijao");
        try {
            biblioteca.emprestarLivroPorCpf("feijoada","988881029");
        } catch (Exception exception) {
            System.out.println(exception.getMessage());

        }

        biblioteca.livrosPorStatus("emprestado");
        biblioteca.livrosPorStatus("disponivel");
    }
}
