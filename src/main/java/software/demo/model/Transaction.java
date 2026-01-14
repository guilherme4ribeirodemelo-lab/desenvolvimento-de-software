package software.demo.model;

public class Transaction {
    
    private double valor;
    private OffisetDateTime dataHora;

    public Transaction ( final double valor, final OffisetDateTime dataHora ) {

        this.valor = valor;
        this.dataHora = dataHora;
    }
}
