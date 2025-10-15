public class Dragon extends Personaje {

    private int dañoFuego;
    private int dañoGarra;

    public Dragon(String nombre, int poder, int vida, int dañoFuego, int dañoGarra) {
        super(nombre, poder, vida);
        this.dañoFuego = dañoFuego;
        this.dañoGarra = dañoGarra;
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println("El dragón " + getNombre() + " lanza fuego sobre " + enemigo.getNombre());
        enemigo.setVida(enemigo.getVida() - dañoFuego);
        System.out.println("El fuego causa " + dañoFuego + " de daño.");

    
        enemigo.setVida(enemigo.getVida() - dañoGarra);
        System.out.println("El dragón también araña a " + enemigo.getNombre() + " causando " + dañoGarra + " de daño extra.");

        System.out.println("La vida de " + enemigo.getNombre() + " ahora es: " + enemigo.getVida());
    }

    @Override
    public void curar(Personaje aliado) {
        System.out.println("El dragón " + getNombre() + " usa su energía para regenerarse.");
        setVida(getVida() + 50);
        System.out.println("Su nueva vida es de: " + getVida());
    }
}
