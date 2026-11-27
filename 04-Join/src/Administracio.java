public class Administracio {

    private final int num_poblacio_activa = 50;
    private Treballador[] poblacio_activa;

    public Administracio() {

    poblacio_activa = new Treballador[num_poblacio_activa];

    for (int i = 0; i < num_poblacio_activa; i++) {

        poblacio_activa[i] = new Treballador(
                "Ciutadà-" + i, 25000, 20, 65);

    }
}
public static void main(String[] args) throws InterruptedException {

    Administracio admin = new Administracio();

    for (int i = 0; i < admin.num_poblacio_activa; i++) {

    admin.poblacio_activa[i].start();

}
for (int i = 0; i < admin.num_poblacio_activa; i++) {

    admin.poblacio_activa[i].join();

}
for (int i = 0; i < admin.num_poblacio_activa; i++) {

    System.out.printf("%s -> edat: %d / total: %.2f%n",
            admin.poblacio_activa[i].getName(),
            admin.poblacio_activa[i].getEdat(),
            admin.poblacio_activa[i].getCobrat());

  }  
 }
}