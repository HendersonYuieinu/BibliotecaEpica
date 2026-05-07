public class DVD extends ItemBiblioteca {

    public DVD(String titulo, int anoPublicacao) {
        super(titulo, anoPublicacao);
    }

    public double calcularMulta(int diasAtraso){
        if(diasAtraso > 7){
            return 7 + (diasAtraso - 7) * 2;
        }
        return diasAtraso * 1.0;
    }
}
