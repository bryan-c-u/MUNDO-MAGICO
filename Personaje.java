public class Personaje{
    private String nombre;
    private int poder;
    private int vida;

    public Personaje(String nombre, int poder, int vida){
        this.nombre= nombre;
        this.poder= poder;
        this.vida= vida;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPoder() {
        return poder;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida){
        this.vida = vida;
    }
    public void mostrarInformacion(){
        System.out.println("El nombre del personaje es :" + nombre + " la cantidad de su poder es : "+ poder + " su cantidad de vida es : "+ vida);
    }

    public void atacar(Personaje enemigo){

    }

    public void curar(Personaje enemigoACurar){

    }
}