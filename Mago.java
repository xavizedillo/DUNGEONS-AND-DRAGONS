public class Mago extends Personaje{

    protected String tipoMagia;
    protected int mana;

    public Mago (String nombre, int edad, String raza, double nivel, String tipoMagia, int mana){

        super(nombre, edad, raza, nivel);
        this.tipoMagia = tipoMagia;
        this.mana = mana;

    }


    //Metodos

    

    public void lanzarHechizo(){

        System.out.println("El mago " + nombre + "lanza un hechizo de tipo: " + tipoMagia);
        mana -= 10;
        
    }

    public void mostrarMana(){
        System.out.println("Su mana es de: " + mana);

    }

    public void recargarMana(){
        mana += 20;
        System.out.println("Su mana ha aumentado, ahora es de: " + mana);
    }


}