public class Main {
    public static void main(String[] args) {
        
        Guerrero guerrero = new Guerrero("Bryan", 70, 220, 45);
        Mago mago = new Mago("Merlín", 85, 180, 30, 50);
        Dragon dragon = new Dragon("Maiki", 120, 320, 60, 45);
        Elfo elfo = new Elfo("Jeremy", 75, 190, 35, 25);
        Gigante gigante = new Gigante("Thomas", 95, 300, 50, 40);

        System.out.println("COMIENZA LA BATALLA\n");

        
        dragon.atacar(guerrero);
        guerrero.atacar(dragon);
        mago.curar(guerrero);

        
        System.out.println("\n RONDA 2 ");
        elfo.atacar(dragon);
        gigante.atacar(elfo);
        mago.atacar(gigante);

        System.out.println("\n RONDA 3 ");
        dragon.atacar(mago);
        guerrero.atacar(gigante);
        elfo.curar(guerrero);

       
        System.out.println("\n EL FINAL SE ACERCA ");
        gigante.atacar(dragon);
        dragon.atacar(gigante);

        System.out.println("\nFIN DE LA BATALLA \n");

        System.out.println("🏅 RESULTADOS FINALES 🏅");
        guerrero.mostrarInformacion();
        mago.mostrarInformacion();
        dragon.mostrarInformacion();
        elfo.mostrarInformacion();
        gigante.mostrarInformacion();
    }
}
