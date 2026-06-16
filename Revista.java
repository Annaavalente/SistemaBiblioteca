public class Revista extends Livro implements Emprestavel {
    
    public Revista(String titulo, String autor, int ano) {
        super(titulo, autor, ano);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Revista: " + getTitulo() + " - " + getAutor() + " (" + getAno() + ")");
    }
    
    @Override
    public void emprestar() {
        System.out.println("Revista emprestada.");
    }

    @Override
    public void devolver() {
        System.out.println("Revista devolvido.");
    }

}
