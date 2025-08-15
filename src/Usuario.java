import java.util.ArrayList;

public class Usuario {
    private String nome;
    private String cpf;
    private ArrayList<Livro> livrosEmprestados;

    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.livrosEmprestados = new ArrayList<>();
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + this.nome);
        System.out.println("cpf: " + this.cpf);
        System.out.println("livrosemprestados: " + this.livrosEmprestados);
    }

    public ArrayList<Livro> getLivrosEmprestados() {
        return this.livrosEmprestados;
    }


    public String getNome() {
        return this.nome;
    }

    public String getCpf() {
        return this.cpf;
    }
}