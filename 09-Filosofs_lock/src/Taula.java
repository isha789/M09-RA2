
public class Taula {

    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numFilosofs) {

        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];

        // Create forks
        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }

        // Create philosophers and assign forks
        for (int i = 0; i < numFilosofs; i++) {

            comensals[i] = new Filosof("Fil" + i);

            comensals[i].setForquillaEsquerra(forquilles[i]);

            comensals[i].setForquillaDreta(
                    forquilles[(i + 1) % numFilosofs]);
        }
    }

    public void showTaula() {

        for (int i = 0; i < comensals.length; i++) {

            System.out.println("Comensal:"
                    + comensals[i].getName()
                    + " esq:" + forquilles[i].getNum()
                    + " dret:"
                    + forquilles[(i + 1) % forquilles.length].getNum());
        }

        System.out.println("------------------------------");
    }

    public void cridarATaula() {

        for (int i = 0; i < comensals.length; i++) {

            comensals[i].start();

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public static void main(String[] args) {

        Taula taula = new Taula(4);

        taula.showTaula();

        taula.cridarATaula();
    }
}
