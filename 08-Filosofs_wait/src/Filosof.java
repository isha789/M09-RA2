
public class Filosof extends Thread {

    private int numero;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;

    public Filosof(int numero) {
        super("Fil" + numero);
        this.numero = numero;
        this.gana = 0;
    }

    public void setForquillaEsquerra(Forquilla f) {
        this.forquillaEsquerra = f;
    }

    public void setForquillaDreta(Forquilla f) {
        this.forquillaDreta = f;
    }

    public boolean agafarForquillaEsquerra()
            throws InterruptedException {

        synchronized (forquillaEsquerra) {

            if (forquillaEsquerra.getPropietari()
                    == Forquilla.LLIURE) {

                forquillaEsquerra.setPropietari(numero);
                return true;
            }

            System.out.println(getName()
                    + " espera forquilla esq en mans de:"
                    + forquillaEsquerra.getPropietari());

            int temps = (int) (Math.random() * 501) + 500;
            forquillaEsquerra.wait(temps);

            return false;
        }
    }

    public boolean agafarForquillaDreta() {

        synchronized (forquillaDreta) {

            if (forquillaDreta.getPropietari()
                    == Forquilla.LLIURE) {

                forquillaDreta.setPropietari(numero);
                return true;
            }

            return false;
        }
    }

    public void dixarForquilles() {

        synchronized (forquillaDreta) {

            if (forquillaDreta.getPropietari() == numero) {

                forquillaDreta.setPropietari(
                        Forquilla.LLIURE);

                forquillaDreta.notifyAll();
            }
        }

        synchronized (forquillaEsquerra) {

            if (forquillaEsquerra.getPropietari() == numero) {

                forquillaEsquerra.setPropietari(
                        Forquilla.LLIURE);

                forquillaEsquerra.notifyAll();
            }
        }
    }

    public void agafarForquilles()
            throws InterruptedException {

        boolean teForquilles = false;

        while (!teForquilles) {

            System.out.println(getName()
                    + " intenta agafar forquilla esquerra");

            if (agafarForquillaEsquerra()) {

                if (agafarForquillaDreta()) {

                    teForquilles = true;

                    System.out.println(getName()
                            + " té forquilles esq("
                            + forquillaEsquerra.getNumero()
                            + ") dreta("
                            + forquillaDreta.getNumero()
                            + ") i gana:" + gana);

                } else {

                    dixarForquilles();

                    gana++;

                    synchronized (forquillaDreta) {

                        int temps =
                                (int) (Math.random() * 501) + 500;

                        forquillaDreta.wait(temps);
                    }
                }

            } else {
                gana++;
            }
        }
    }

    public void menjar() throws InterruptedException {

        System.out.println(getName() + " menja");

        int temps = (int) (Math.random() * 1001) + 1000;

        Thread.sleep(temps);

        System.out.println(getName()
                + " ha acabat de menjar");

        gana = 0;
    }

    public void pensar() throws InterruptedException {

        System.out.println(getName() + " pensant");

        int temps = (int) (Math.random() * 1001) + 1000;

        Thread.sleep(temps);
    }

    @Override
    public void run() {

        while (!isInterrupted()) {

            try {

                agafarForquilles();

                try {
                    menjar();
                } finally {
                    dixarForquilles();
                }

                pensar();

            } catch (InterruptedException e) {

                dixarForquilles();
                interrupt();
            }
        }
    }
}

