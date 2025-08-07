public class LeituraInvalidaException extends Exception {
    public LeituraInvalidaException(int indice, double valor) {
        super("Leitura inválida na posição " + indice + ": " + valor + "°C");
    }
}