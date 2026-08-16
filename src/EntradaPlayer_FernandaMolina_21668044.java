import java.util.Scanner;


public class EntradaPlayer_FernandaMolina_21668044 {
    private final Scanner sc = new Scanner(System.in);

    //leer entrada
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("ingrese un nuevamente");
            }}}

    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();}

    //caso en que el texto puede ser vacio (el pokemon no tiene habilidad.. etc)
    public String leerTextoOVacio(String mensaje) {
        String texto = leerTexto(mensaje);
        return texto.isEmpty() ? null : texto;
    }

    //caso de si o no || s/n
   public boolean leerBool(String mensaje) {
        String texto = leerTexto(mensaje).toLowerCase();
        return texto.equals("s") || texto.equals("si"); //caso de verdadero
    }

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
