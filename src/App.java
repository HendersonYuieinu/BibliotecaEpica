public class App {
    public static void main(String[] args) throws Exception {
        Livro livro = new Livro("O senhor dos anais", 1501);
        Usuario usuario = new Usuario("Matheus galaseca");

        usuario.pegarEmprestado(livro);

        System.out.println(livro.isDisponivel());
    }
}
