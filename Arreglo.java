public class Arreglo {

    public static int NRO_USUARIOS = 10;
    public static String []nombre = new String [NRO_USUARIOS];
    public static float [] sueldo = new float [NRO_USUARIOS];
    static int proximoUsuario = 0;

    public static void main(String [] args){

        agregarUsuario("Maria",2137);
        agregarUsuario("José",2167);        
        agregarUsuario("Parrila",2367);
        agregarUsuario("Andrea",127);
        agregarUsuario("Diego",13327);
        ordenarPorSalario(0, proximoUsuario - 1);
        showUsers();

    }
     
    public static int borrarRegistro(int indice){
        if ((indice >= 0) && (indice < NRO_USUARIOS)){
             if(indice >= proximoUsuario){
                //salida por intento de borrar un usuario inexistente
                return -1;
            }else{
                //Borra un registro guardado entre el número actual de usuarios y else
                //indice a borrar
                for (int i = indice +1; i<proximoUsuario; i++){
                    nombre[i-1] = nombre[i];
                    sueldo[i-1] = sueldo[i];
                }
                proximoUsuario--;
                return 1;
            }
        }else{
            return 0;
        }
    }
    
    public static void agregarUsuario(String nombre, float salario){
        escribirRegistro(proximoUsuario, nombre, salario);
        proximoUsuario++;   
        if (proximoUsuario >= NRO_USUARIOS){
            proximoUsuario = NRO_USUARIOS -1;
            System.out.println("Se alcanzó el máximo de usuarios");
        }
    }

    public static void showUsers(){
        for (int i = 0; i < proximoUsuario; i++){
            imprimirUsuario(i);
        }
    }    
    
    public static void imprimirUsuario(int indice){
        if ((indice >= 0) && (indice < NRO_USUARIOS)){
            System.out.println("* " + nombre[indice] + "    " + sueldo[indice]);
        }else{
            System.out.println("Índice de usuario erroneo");
        }
    }
    public static int escribirRegistro(int indice, String n, float s) {
        if ((indice >= 0) && (indice < NRO_USUARIOS)){
            nombre[indice] = n;
            sueldo[indice] = s;
            return 1;
        } else {
            return 0;
        }
    }

    public static void ordenar(){
        for (int i = 0; i < proximoUsuario -1; i++){
            for (int j = 0; j < proximoUsuario -1 -i; j++){
                if (nombre[i].compareTo(nombre[j+1])>0) {
                    String tempNombre = nombre[i];
                    nombre[i] = nombre [j + 1];
                    nombre[j + 1] = tempNombre;

                    float tempSueldo = sueldo[i];
                    sueldo[i] = sueldo [j + 1];
                    sueldo [j + 1] = tempSueldo;
                }
            }
        }
    }

    public static void ordenarPorSalario(int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = (izquierda + derecha) / 2;

            ordenarPorSalario(izquierda, medio);
            ordenarPorSalario(medio + 1, derecha);

            merge(izquierda, medio, derecha);
        }
    }

    private static void merge(int izquierda, int medio, int derecha) {
        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;

        float[] sueldoIzq = new float[n1];
        float[] sueldoDer = new float[n2];
        String[] nombreIzq = new String[n1];
        String[] nombreDer = new String[n2];

        for (int i = 0; i < n1; i++) {
            sueldoIzq[i] = sueldo[izquierda + i];
            nombreIzq[i] = nombre[izquierda + i];
        }
        for (int j = 0; j < n2; j++) {
            sueldoDer[j] = sueldo[medio + 1 + j];
            nombreDer[j] = nombre[medio + 1 + j];
        }

        int i = 0, j = 0, k = izquierda;

        while (i < n1 && j < n2) {
            if (sueldoIzq[i] <= sueldoDer[j]) {
                sueldo[k] = sueldoIzq[i];
                nombre[k] = nombreIzq[i];
                i++;
            } else {
                sueldo[k] = sueldoDer[j];
                nombre[k] = nombreDer[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            sueldo[k] = sueldoIzq[i];
            nombre[k] = nombreIzq[i];
            i++;
            k++;
        }

        while (j < n2) {
            sueldo[k] = sueldoDer[j];
            nombre[k] = nombreDer[j];
            j++;
            k++;
        }
    }
}

