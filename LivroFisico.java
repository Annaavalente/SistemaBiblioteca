public class LivroFisico extends Livro implements Emprestavel {

    public LivroFisico(String titulo, String autor, int ano) {
        super(titulo, autor, ano);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Livro Físico: " + getTitulo() + " - " + getAutor() + " (" + getAno() + ")");
    }
    
    @Override
    public void emprestar() {
        System.out.println("Livro físico emprestado.");
    }

    @Override
    public void devolver() {
        System.out.println("Livro físico devolvido.");
    }
    
}