
import java.util.Random;

public class Soci extends Thread {

    private Compte compte;

    private static final float aportacio = 10f;
    private static final int esperaMax = 100;
    private static final int maxAnys = 10;

    private Random random = new Random();

    public Soci() {
        compte = Compte.getInstance();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {

        for (int mes = 0; mes < maxAnys * 12; mes++) {

            synchronized (compte) {

                if (mes % 2 == 0) {

                    compte.setSaldo(
                        compte.getSaldo() + aportacio
                    );

                } else {

                    compte.setSaldo(
                        compte.getSaldo() - aportacio
                    );
                }
            }

            try {
                Thread.sleep(random.nextInt(esperaMax + 1));

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
