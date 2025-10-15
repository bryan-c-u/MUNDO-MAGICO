public class Guerrero extends Personaje {

    int dañoGuerrero;

     public Guerrero(String nombre, int poder , int vida , int dañoGuerrero){
        super(nombre,poder,vida);
        
        this.dañoGuerrero = dañoGuerrero;
     }

     @Override

     public void atacar(Personaje enemigo){
        System.out.println("el guerrero : "+ getNombre() + " ataca a "+  enemigo.getNombre());
        System.out.println("y le quita "+ dañoGuerrero );
        enemigo.setVida(enemigo.getVida() - dañoGuerrero);
        System.out.println("la vida del enemigo es de :" + enemigo.getVida());
     }
}
