
import java.util.Locale;

public class Associacio {

    private static final int numSocis = 1000;

    private Soci[] socis;

    public Associacio() {

        socis = new Soci[numSocis];

        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
        }
    }

    public void iniciaCompteTempsSocis() {

        for (int i = 0; i < numSocis; i++) {
            socis[i].start();
        }
    }

    public void esperaPeriodeSocis()
            throws InterruptedException {

        for (int i = 0; i < numSocis; i++) {
            socis[i].join();
        }
    }

    public void mostraBalancComptes() {

        System.out.printf(
            Locale.forLanguageTag("ca-ES"),
            "Saldo: %.2f%n",
            Compte.getInstance().getSaldo()
        );
    }

    public static void main(String[] args)
            throws InterruptedException {

        Associacio associacio = new Associacio();

        associacio.iniciaCompteTempsSocis();

        associacio.esperaPeriodeSocis();

        associacio.mostraBalancComptes();
    }
}
