public class Gigante extends Personaje {

    private int dañoMazazo;
    private int dañoPisoton;

    public Gigante(String nombre, int poder, int vida, int dañoMazazo, int dañoPisoton) {
        super(nombre, poder, vida);
        this.dañoMazazo = dañoMazazo;
        this.dañoPisoton = dañoPisoton;
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println("El gigante " + getNombre() + " levanta su maza y golpea con fuerza a " + enemigo.getNombre());
        enemigo.setVida(enemigo.getVida() - dañoMazazo);
        System.out.println("El mazazo causa " + dañoMazazo + " de daño.");

      
        enemigo.setVida(enemigo.getVida() - dañoPisoton);
        System.out.println("Luego, " + getNombre() + " da un pisotón que sacude el suelo, causando " + dañoPisoton + " de daño adicional.");

        System.out.println("La vida de " + enemigo.getNombre() + " ahora es: " + enemigo.getVida());
    }

    @Override
    public void curar(Personaje aliado) {
        System.out.println("🪶 El gigante " + getNombre() + " golpea el suelo y recupera energía.");
        setVida(getVida() + 40);
        System.out.println("Su nueva vida es: " + getVida());
    }
}

