public class ItemBiblioteca {
    private String codigo;
    private String titulo;
    private int anoPublicacao;
    private boolean disponivel = true;
    
    public ItemBiblioteca(String titulo, int anoPublicacao) {
        if(anoPublicacao <= 1500 || anoPublicacao > 2026){
            System.out.println("Ano de publicação inválido.");
            return;
        }
        this.codigo = "LIB-00222301";
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public boolean emprestar(){
        if(this.disponivel){
            this.disponivel = false;
            return true;
        }
        return false;
    }

    public void devolver(){
        this.disponivel = true;
    }

    public double calcularMulta(int diasAtraso){
        return 0;
    }
    

}
