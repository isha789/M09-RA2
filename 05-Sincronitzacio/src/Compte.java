
public class Compte {

    private float saldo;

    private static final Compte instancia = new Compte();

    private Compte() {
        saldo = 0;
    }

    public static Compte getInstance() {
        return instancia;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
}
