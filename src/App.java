public class App {
    public static void main(String[] args) throws Exception {
        // cenario 1 - emprestimo normal.
        Livro livro = new Livro("O senhor dos anais", 1501);
        Usuario usuario = new Usuario("Matheus galaseca");

        usuario.pegarEmprestado(livro);
        System.out.println(livro.isDisponivel());

        // cenario 2 - tentativa de pegar item indisponivel.
        Usuario usuario2 = new Usuario("Marta");
        usuario2.pegarEmprestado(livro);





        // cenario 3 - limite de itens.
        DVD dvd = new DVD("Espanta tubaroes", 2000);
        dvd.setCodigo("DVD-0001");
        
        usuario.pegarEmprestado(dvd);

        Revista revista = new Revista("caca palavras", 2026);
        revista.setCodigo("revista-0092");

        usuario.pegarEmprestado(revista);

        Livro livro2 = new Livro("mob dick", 1600);
        livro2.setCodigo("LIB-020132");

        usuario.pegarEmprestado(livro2);

        Livro livro3 = new Livro("o grande principe", 1700);
        livro3.setCodigo("LIB-02033");

        usuario.pegarEmprestado(livro3);





        // cenario 4 - calculo porlimofico das multas.
        double multalivro = usuario.devolverItem("LIB-00222301", 5);
        double multaDVD = usuario.devolverItem("DVD-0001", 10);
        double multarevista = usuario.devolverItem("revista-0092", 10003);

        System.out.println("Multa do livro '" + livro.getTitulo() + "': R$ " + multalivro);
        System.out.println("Multa do DVD '" + dvd.getTitulo() + "': R$ " + multaDVD);
        System.out.println("Multa da revista '" + revista.getTitulo() + "': R$ " + multarevista);





        // cenario 5 - Validação de encapsulamento.
        Usuario usuario3 = new Usuario("Allan");
        usuario3.pegarEmprestado(livro);

        // livro.disponivel = true; causa erro.

        Livro livro_date_erro = new Livro("Livro do futuro", 3060);

    }
}
