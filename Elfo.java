public class Elfo extends Personaje {

    private int dañoFlecha;
    private int poderMagico;

    public Elfo(String nombre, int poder, int vida, int dañoFlecha, int poderMagico) {
        super(nombre, poder, vida);
        this.dañoFlecha = dañoFlecha;
        this.poderMagico = poderMagico;
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println("El elfo " + getNombre() + " dispara una flecha a " + enemigo.getNombre());
        enemigo.setVida(enemigo.getVida() - dañoFlecha);
        System.out.println("La flecha causa " + dañoFlecha + " de daño.");

       
        enemigo.setVida(enemigo.getVida() - poderMagico);
        System.out.println("Usa su magia para infligir " + poderMagico + " de daño adicional.");

        System.out.println("La vida de " + enemigo.getNombre() + " ahora es: " + enemigo.getVida());
    }

    @Override
    public void curar(Personaje aliado) {
        System.out.println("El elfo " + getNombre() + " utiliza la magia de la naturaleza para curar a " + aliado.getNombre());
        aliado.setVida(aliado.getVida() + 30);
        System.out.println(" La vida de " + aliado.getNombre() + " ahora es: " + aliado.getVida());
    }
}
