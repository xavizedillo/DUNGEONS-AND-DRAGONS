public class Personaje{

    //Atributos
    public String nombre;
    private int edad;
    private String raza;
    private double nivel;
    public int totalPersonajes;


    //CONSTRUCTORES
    public Personaje(){

    }

    public Personaje(String nombre, int edad, String raza, double nivel){
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.nivel = nivel;
    }

    //Metodos
    public void mostrarInfo(){
        System.out.println("Su nombre de su personaje es: " + nombre);
        System.out.println("Su edad es: " + edad);
        System.out.println("Su raza es: " + raza);
        System.out.println("Su nivel es" + nivel);
    }

    public void saludar(){
        System.out.println(" El personaje" + nombre + "saluda al reino");
    }

    public void subirNivel(){

        nivel += 1;
        System.out.println ("Su nivel ha aumentado 1, ahora su nivel es de: " + nivel);

    }

    public void entrenar(){

        nivel += 1;
         System.out.println ("Su nivel ha aumentado 2, ahora su nivel es de: " + nivel);

    }

    public void sumarPersonaje(){
         totalPersonajes += 1;
         System.out.println("El total de personajes ahora son: " + totalPersonajes);
    }


    //Getters and setters

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setEdad(int edad){
        this.edad = edad;
    }

    public void setRaza(String raza){
        this.raza = raza;
    }

    public void setNivel(double nivel){
        this.nivel = nivel;
    }

    public void getNombre(String nombre){
        this.nombre = nombre;
    }

    public void getEdad(int edad){
        this.edad = edad;
    }

    public void getRaza(String raza){
        this.raza = raza;
    }

    public void getNivel(double nivel){
        this.nivel = nivel;
    }

    


}