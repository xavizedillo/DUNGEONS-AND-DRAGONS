public class Guerrero extends Personaje{

    protected String arma;
    protected int fuerza;



    public Guerrero(String nombre, int edad, String raza, double nivel, String arma, int fuerza){

        super (nombre,edad,raza,nivel);

        this.arma = arma;
        this.fuerza = fuerza;

    }

    public void atacar(){
        
        System.out.println("El guerrero: " + nombre + "ataca con su arma " + arma);
    
     }

    public void entrenarFuerza(){
        fuerza += 5;
        
     }

     public void mostrarFuerza(){
        System.out.println("Su fuerza ha aumentado un 5, ahora es de: " + fuerza);
     }


    
    
}