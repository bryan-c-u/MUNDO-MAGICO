public class Mago extends Personaje {

    int dañoHechizo1;
    int Hechizo2;

    public Mago(String nombre, int poder, int vida, int dañoHechizo1, int Hechizo2) {
        super(nombre, poder, vida);

        this.dañoHechizo1 = dañoHechizo1;
        this.Hechizo2 = Hechizo2;
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(getNombre() + " lanza un hechizo a " + enemigo.getNombre());
        enemigo.setVida(enemigo.getVida() - dañoHechizo1);
        System.out.println("La vida de " + enemigo.getNombre() + " ahora es " + enemigo.getVida());
    }

    @Override
    public void curar(Personaje enemigoACurar) {
        System.out.println(getNombre() + " usa magia para curar a :" + enemigoACurar.getNombre());
        enemigoACurar.setVida(enemigoACurar.getVida() + Hechizo2);
        System.out.println("La nueva vida de " + enemigoACurar.getNombre() + " es " + enemigoACurar.getVida());
    }
}
