public abstract class Carta_FernandaMolina_21668044 {
//atributos
    private static int contadorid = 0;
    private final int id;
    private final String expansion;
    private final int numero;
    private final String nombre;

    // constructor
    protected Carta_FernandaMolina_21668044(String expansion, int numero, String nombre) {
        this.expansion = expansion;
        this.numero = numero;
        this.nombre = nombre;
        this.id = contadorid++;
    }

    //getters
    public String getExpansion() {
        return expansion;
    }

    public int getNumero() {
        return numero;
    }

    public int getId(){ return id;
    }

    public String getNombre() {
        return nombre;
    }

    //metodo para pasarlo a string!
    @Override
    public String toString() {
        return nombre + " (" + expansion + " #" + numero + ")";
    }
}
