import java.util.ArrayList;
public class Usuario {
    private String nome;
    private ArrayList<ItemBiblioteca> itensEmprestados;
    private double multa = 0.0;

    public Usuario(String nome) {
        this.nome = nome;
        this.itensEmprestados = new ArrayList<>();
    }

    public boolean pegarEmprestado(ItemBiblioteca item){

        if(item.isDisponivel() == false){
            System.out.println("O item " + item.getTitulo() + " não esta disponivel XD");
            return false;
        }
        if(itensEmprestados.size() >= 3){
            System.out.println("O item " + item.getTitulo() + " nao cabe mais na lista do " + this.nome);
            return false;
        }
        item.emprestar();
        itensEmprestados.add(item);
        return true;
    }

    public double devolverItem(String codigoItem, int diasAtraso){
        for(ItemBiblioteca item : itensEmprestados){
            if(item.getCodigo().equals(codigoItem)){
                item.devolver();
                this.multa = item.calcularMulta(diasAtraso);
                itensEmprestados.remove(item);
                return this.multa;
            }
        }
        System.out.println("Item não encontrado.");
        return 0.0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<ItemBiblioteca> getItensEmprestados() {
        return itensEmprestados;
    }

    public void setItensEmprestados(ArrayList<ItemBiblioteca> itensEmprestados) {
        this.itensEmprestados = itensEmprestados;
    }

    public double getMulta() {
        return multa;
    }

    public void setMulta(double multa) {
        this.multa = multa;
    }
}
