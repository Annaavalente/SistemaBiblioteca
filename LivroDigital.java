public class LivroDigital extends Livro implements Emprestavel {
    
    public LivroDigital(String titulo, String autor, int ano) {
        super(titulo, autor, ano);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Livro Digital: " + getTitulo() + " - " + getAutor() + " (" + getAno() + ")");
    }

    @Override
    public void emprestar() {
        System.out.println("Livro digital emprestado.");
    }

    @Override
    public void devolver() {
        System.out.println("Livro digital devolvido.");
    }

}
