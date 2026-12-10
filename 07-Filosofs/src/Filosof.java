
public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;

    public Filosof(String nom) {
        super(nom);
        gana = 0;
    }

    public void setForquillaEsquerra(Forquilla f) {
        forquillaEsquerra = f;
    }

    public void setForquillaDreta(Forquilla f) {
        forquillaDreta = f;
    }

    private void dormir(int minim, int maxim) {
        int temps = (int) (Math.random() * (maxim - minim + 1)) + minim;

        try {
            Thread.sleep(temps);
        } catch (InterruptedException e) {
            interrupt();
        }
    }

    public void menjar() {

        boolean haMenjat = false;

        while (!haMenjat) {

            if (!forquillaEsquerra.isEnUs()) {

                forquillaEsquerra.setEnUs(true);

                System.out.println("Filòsof: " + getName()
                        + " agafa la forquilla esquerra "
                        + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {

                    forquillaDreta.setEnUs(true);

                    System.out.println("Filòsof: " + getName()
                            + " agafa la forquilla dreta "
                            + forquillaDreta.getNumero());

                    System.out.println("Filòsof: " + getName() + " menja");

                    dormir(1000, 2000);

                    System.out.println("Filòsof: " + getName()
                            + " ha acabat de menjar");

                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);

                    gana = 0;
                    haMenjat = true;

                } else {

                    forquillaEsquerra.setEnUs(false);

                    System.out.println("Filòsof: " + getName()
                            + " deixa l'esquerra("
                            + forquillaEsquerra.getNumero()
                            + ") i espera (dreta ocupada)");
                }
            }

            if (!haMenjat) {
                gana++;

                System.out.println("Filòsof: " + getName()
                        + " gana=" + gana);

                dormir(500, 1000);
            }
        }
    }

    public void pensar() {

        System.out.println("Filòsof: " + getName() + " pensant");

        dormir(1000, 2000);
    }

    @Override
    public void run() {

        while (!isInterrupted()) {

            menjar();

            if (!isInterrupted()) {
                pensar();
            }
        }
    }
}
