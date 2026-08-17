import java.util.List;

/**
 * Clase la cual representa un ataque que puede usar un pokemon.
 * Guarda estadisticas como el costo, el id de creacion, nombre, desc y
 * estados en caso de aplicarlos.
 */
public class Ataque_FernandaMolina_21668044 {

    private static int contadorId = 0;
    private final int id;
    private final List<Costo> costo;
    private final String nombre;
    private final String descripcion;
    private final int dano;
    private final Efecto_FernandaMolina_21668044 efecto;

    /**
     * Constructor para crear un ataque el cual puede designarse a objetos de la clase pokemon.
     * @param costo es el costo que requiere para realizar el ataque (cantidad:int y tipoEnergia)
     * @param nombre nombre visible del ataque para facilitarles a los jugadores
     * @param descripcion Descripcion del ataque (opcional), narra el tipo y que tan poderoso es
     * @param dano cantidad numerica de dano que puede hacer
     * @param efecto estado alterado que puede aplicar al rival (dormido, paralizado, envenenado...)
     */
    public Ataque_FernandaMolina_21668044(List<Costo> costo,String nombre,String descripcion,int dano,Efecto_FernandaMolina_21668044 efecto) {
        this.id = contadorId++;
        this.costo = costo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.dano = dano;
        this.efecto = efecto;
    }


    public int getId() {
        return id;
    }

    public List<Costo> getCosto() {
        return costo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getDano() {
        return dano;
    }

    public Efecto_FernandaMolina_21668044 getEfecto() {
        return efecto;
    }


    /**
     * Convierte el dano en String, facilita la visualizacion a los jugadores
     * @return cadena con el formato "Nombre (X dano)"
     */
    @Override
    public String toString() {
        return nombre + " (" + dano + " dano)";
    }

    /**
     * Representa el costo necesario para usar un ataque.
     * Junta la cantidad numerica y el tipo de carta necesario
     */
    public static class Costo {
        private final int cantidad;
        private final String tipoEnergia;

        /**
         * Crea un nuevo costo respecto los parametros
         * @param cantidad cantidad numerica de cartas las cuales se necesitan (minimo 0)
         * @param tipoEnergia tipo de carta de energia la cual se necesita para ejecutar un ataque
         */
        public Costo(int cantidad, String tipoEnergia) {
            this.cantidad = cantidad;
            this.tipoEnergia = tipoEnergia;
        }

        public int getCantidad() {
            return cantidad;
        }
        public String getTipoEnergia() {
            return tipoEnergia;
        }

        /**
         * Convierte el costo en string, facilitando su visualizacion a los jugadores
         * @return cadena con el formato "X (tipoEnergia)"
         */
        @Override
        public String toString() {
            return cantidad + " " + tipoEnergia;}}
}
