public class Main{

    public static void main(String[] args) {
        
        PedirDatos pd = new PedirDatos();
        
        String nombrePD;
        int edadPD;
        String razaPD;
        double nivelPD;
        String tipoMagiaPD;
        int manaPD;
        String armaPD;
        int fuerzaPD;
        
        int opc;

        opc = pd.pedirEntero("Indique la opcion que quiere realizar \n 1.- Crear Mago \n 2.-Crear guerrero \n 3.- Mostrar total de personajes \n 4.- Salir ", 1,4);

        while (opc != 4 ){

            double totalPersonajesPD;


            switch (opc) {
                case 1 :

                    
                    nombrePD = pd.pedirCadna("Ingrese el nombre de su mago");
                    edadPD = pd.pedirEntero("Cual es la edad de su mago?", 1, 100000);
                    razaPD = pd.pedirCadna("Cual esu su raza");
                    nivelPD = pd.pedirDecimal("Cual es su nivel de su mago:");
                    tipoMagiaPD = pd.pedirCadna("Cual es su tipo de magia");
                    manaPD = pd.pedirEntero("Indique el mana de su personaje");

                    Mago mago1 = new Mago(nombrePD, edadPD, razaPD, nivelPD, tipoMagiaPD, manaPD);

                    mago1.mostrarInfo();
                    mago1.saludar();
                    mago1.lanzarHechizo();
                    mago1.mostrarMana();
                    


                    break;

                case 2:

                    

                    nombrePD = pd.pedirCadna("Ingrese el nombre de su guerrero");
                    edadPD = pd.pedirEntero("Cual es la edad de su guerrero", 1, 100000);
                    razaPD = pd.pedirCadna("Cual esu su raza");
                    nivelPD = pd.pedirDecimal("Cual es su nivel de su guerrero:");
                    armaPD = pd.pedirCadna("Cual es su arma");
                    fuerzaPD = pd.pedirEntero("Indique la fuerza de su personaje");

                    Guerrero guerrero1 = new Guerrero(nombrePD, edadPD, razaPD, nivelPD, armaPD, fuerzaPD );
                    break;

                    

                case 3:
                    
                    System.out.println("El numero de personajes son: 2 ");
                    
                    break;

                default:
                    throw new AssertionError();
            }

            opc = pd.pedirEntero("Indique la opcion que quiere realizar \n 1.- Crear Mago \n 2.-Crear guerrero \n 3.- Mostrar total de personajes \n ", 1,4);

        }



    }

}