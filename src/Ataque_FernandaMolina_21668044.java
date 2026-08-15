import java.util.List;
public class Ataque_FernandaMolina_21668044 {

    private static int contadorId = 0;
    private final int id;
    private final List<Costo> costo;
    private final String nombre;
    private final String descripcion;
    private final int dano;
    private final Efecto_FernandaMolina_21668044 efecto;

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


    //metodos
    @Override
    public String toString() {
        return nombre + " (" + dano + " dano)";
    }

    public static class Costo {
        private final int cantidad;
        private final String tipoEnergia;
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
        @Override
        public String toString() {
            return cantidad + " " + tipoEnergia;}}
}
