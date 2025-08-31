public class Endereco {
    private final String rua;
    private final int numero;

    public Endereco(String rua, int numero) {
        this.rua = rua;
        this.numero = numero;
    }

    public String getRua() {
        return rua;
    }
    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return rua + ", " + numero;
    }
}
