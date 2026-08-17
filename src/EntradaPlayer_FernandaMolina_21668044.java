import java.util.Scanner;

/**
 * Funciona como un scanner de entrada la cual lee y valida lo que quiere un jugador respecto
 * a numeros, opciones, strings, si/no con metodos del programa
 */
public class EntradaPlayer_FernandaMolina_21668044 {
    private final Scanner sc = new Scanner(System.in);

    /**
     * Lee un numero entero desde la consola mostrando un mensaje
     * Si el usuario ingresa un numero invalido se vuelve a pedir hasta que ingrese algo valido
     * @param mensaje mensaje a mostrar
     * @return numero entero ingresado por el usuario
     */
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero nuevamente");
            }}}

    /**
     * Lee un texto (string) desde la consola y muestra un mensaje.
     * @param mensaje mensaje a mostrar
     * @return texto ingresado
     */
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();}

    /**
     * Lee un texto (String) desde la consola y muestra un mensaje.
     * A diferencia de {@link #leerTexto(String)} es posible que el usuario ingrese vacio (nulo).
     * Se utiliza para campos opcionales (si un pokemon no tiene habilidad, evolucion, etc)
     * @param mensaje mensaje mostrar
     * @return texto ingresado por el usuario el cual puede ser nulo tambien
     */
    public String leerTextoOVacio(String mensaje) {
        String texto = leerTexto(mensaje);
        return texto.isEmpty() ? null : texto;
    }

    /**
     * Lee una respuesta desde la consola
     * Puede ser si/no.
     * @param mensaje mensaje a mostrar
     * @return true si el usuario respondio si/s (no afectan mayusculas/minusculas)
     *         false en otros casos
     */
   public boolean leerBool(String mensaje) {
        String texto = leerTexto(mensaje).toLowerCase();
        return texto.equals("s") || texto.equals("si");
    }

    /**
     * Muestra los tipos de energias {@link TipoEnergia_FernandaMolina_21668044} y pide al
     * usuario que elija uno.
     * Verifica que la opcion sea valida o sino avisa el error.
     * Sirve para asignarles tiposEnergia a las resistencias, debilidades, costos a un pokemon
     * @param mensaje mensaje a mostrar
     * @return el nombre del tipo de energia elegido
     */
    public String leerTipoEnergia(String mensaje) {
        TipoEnergia_FernandaMolina_21668044[] tipos = TipoEnergia_FernandaMolina_21668044.values();
        System.out.println(mensaje);
        for (int i = 0; i < tipos.length; i++) {
            System.out.println(i + " - " + tipos[i]);}

        int opcion = leerEntero("elige un tipo: ");
        if (opcion < 0 || opcion >= tipos.length) {
            System.out.println("error, se uso " + tipos[0]);
            return tipos[0].toString();
        }
        return tipos[opcion].toString();
    }

    //caso de que no tenga tipo de debilida y/o resistencia

    /**
     * Muestra los tipos de energias {@link TipoEnergia_FernandaMolina_21668044} y pide al
     * usuario que elija uno.
     * A diferenciad de {@link #leerTipoEnergia(String)}, es opcional y si pone una opcion invalida
     * (-1) dicta que no tiene.
     * En caso de no tener habilidades,resistencias, debilidades. Los cuales son campos opccionales
     * @param mensaje mensaje a mostrar
     * @return nombre del tipo de energia elegido (puede ser nulo)
     */
    public String leerTipoEnergiaopc(String mensaje) {
        TipoEnergia_FernandaMolina_21668044[] tipos = TipoEnergia_FernandaMolina_21668044.values();
        System.out.println(mensaje + " (-1 si no tiene)");
        for (int i = 0; i < tipos.length; i++) {
            System.out.println(i + " - " + tipos[i]);
        }
        int opcion = leerEntero("elige un tipo (-1 si no tiene): ");
        if (opcion < 0 || opcion >= tipos.length) {
            return null;}
        return tipos[opcion].toString();}

    //para costos de un ataque

    /**
     * Lee el tipo de energia del costo de pokemon (para retirada o ataques).
     * Funciona igual que {@link #leerTipoEnergia(String)} sin embargo, agrega la opcion de incolora,
     * la cual funciona como comodin.
     * Si un pokemon su costo es de 1 incolora, puede pagarse con 1 de cualquier tipo.
     * Si la opcion elegida por el usuario no es valida se ocupa incolora de manera default
     * @param mensaje mensaje a mostrar
     * @return nombre del tipo de energia elegido o incolora en caso de invalidez
     */
    public String leerTipoCosto(String mensaje) {
        TipoEnergia_FernandaMolina_21668044[] tipos = TipoEnergia_FernandaMolina_21668044.values();
        System.out.println(mensaje);
        for (int i = 0; i < tipos.length; i++) {
            System.out.println(i + ": " + tipos[i]);}

        System.out.println(tipos.length + ": Incolora");
        int opcion = leerEntero("elige un tipo: ");

        if (opcion == tipos.length) {return "Incolora";}

        if (opcion < 0 || opcion >= tipos.length) {
            System.out.println("error, se uso Incolora");
            return "Incolora";} return tipos[opcion].toString();}
}
