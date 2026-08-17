/**
 * Carta contrato para cartas (Energia, entrenador y pokemon)
 * Consta con un id, numero de expansion, nombre y numero de carta.
 */
public abstract class Carta_FernandaMolina_21668044 {
//atributos
    private static int contadorid = 0;
    private final int id;
    private final String expansion;
    private final int numero;
    private final String nombre;

    /**
     * Construye una carta
     * @param expansion numero de expasion, la cual establecen la antiguedad de la carta (base, escarlata purpura, ...)
     * @param numero numeracion de la carta dentro de la expansion que pertenece
     * @param nombre nombre de la carta, para poder diferenciarla de otros
     */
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

    /**
     * Convierte la carta a String, para facilitar la visualizacion a jugadores
     * @return "NombreCarta expansion #XX"
     * ejemplo: Spoink EscarlataPurpura #67
     */
    @Override
    public String toString() {
        return nombre + " (" + expansion + " #" + numero + ")";
    }
}
