import java.util.ArrayList;

public class Main {
    
    public static void main(String[] args) {

        ArrayList<Livro> acervo = new ArrayList<>();

        acervo.add(new LivroFisico(
            "Senhor dos Anéis: A Sociedade do Anel",
            "J.R.R. Tolkien",
            1954));

        acervo.add(new LivroDigital(
            "1984",
            "George Orwell",
            1949));

        acervo.add(new Revista(
            "Superinteressante",
            "Editora Abril",
            2025));

        for (Livro livro : acervo) {
            livro.exibirInfo();
        }

    }

}
