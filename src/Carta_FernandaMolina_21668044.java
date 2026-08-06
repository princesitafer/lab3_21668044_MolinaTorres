abstract class Carta_MolinaTorres_21668044 {

//atributos
    private final String expansion;
    private final int numero;
    private final String nombre;

    // constructor
    protected Carta_MolinaTorres_21668044(String expansion, int numero, String nombre) {
        this.expansion = expansion;
        this.numero = numero;
        this.nombre = nombre;
    }

    //getters

    public String getExpansion() {
        return expansion;
    }

    public int getNumero() {
        return numero;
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
