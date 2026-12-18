
public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;

    private long iniciGana;
    private long fiGana;
    private long gana;

    public Filosof(String nom) {
        super(nom);
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void setForquillaEsquerra(Forquilla f) {
        forquillaEsquerra = f;
    }

    public void setForquillaDreta(Forquilla f) {
        forquillaDreta = f;
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {

        agafarForquillaEsquerra();
        agafarForquillaDreta();

        System.out.println(getName()
                + " té forquilles esq("
                + forquillaEsquerra.getNum()
                + ") dreta("
                + forquillaDreta.getNum() + ")");
    }

    public void dixarForquilles() {

        forquillaDreta.deixar();
        forquillaEsquerra.deixar();

        System.out.println(getName()
                + " deixa les forquilles");
    }

    public long calcularGana() {

        fiGana = System.currentTimeMillis();

        gana = (fiGana - iniciGana) / 1000;

        return gana;
    }

    public void resetGana() {

        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void menjar() throws InterruptedException {

        agafarForquilles();

        try {

            calcularGana();

            System.out.println(getName()
                    + " menja amb gana " + gana);

            int temps = (int) (Math.random() * 1001) + 1000;

            Thread.sleep(temps);

            System.out.println(getName()
                    + " ha acabat de menjar");

        } finally {

            resetGana();
            dixarForquilles();
        }
    }

    public void pensar() throws InterruptedException {

        System.out.println(getName() + " pensant");

        resetGana();

        int temps = (int) (Math.random() * 1001) + 1000;

        Thread.sleep(temps);
    }

    @Override
    public void run() {

        while (!isInterrupted()) {

            try {

                menjar();

                pensar();

            } catch (InterruptedException e) {

                interrupt();
            }
        }
    }
}
