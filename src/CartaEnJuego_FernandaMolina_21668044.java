import java.util.ArrayList;
import java.util.List;

public class CartaEnJuego_FernandaMolina_21668044 {

    private static int contadorId = 0;
    private final int id;
    private CartaPokemon_FernandaMolina_21668044 carta;
    private final List<CartaPokemon_FernandaMolina_21668044> Evoluciones;
    private final List<CartaEnergia_FernandaMolina_21668044> energias;
    private int danoAcumulado;
    private EstadoPokemon_FernandaMolina_21668044 estado;
    private int turnosEnJuego;


    //constrcutor
    public CartaEnJuego_FernandaMolina_21668044(CartaPokemon_FernandaMolina_21668044 carta) {
        this.id = contadorId++;
        this.carta = carta;
        this.Evoluciones = new ArrayList<>();
        this.energias = new ArrayList<>();
        this.danoAcumulado = 0;
        this.estado = EstadoPokemon_FernandaMolina_21668044.normal;
        this.turnosEnJuego = 0;
    }
    public int getId() {
        return id;}

    public CartaPokemon_FernandaMolina_21668044 getCarta() {
        return carta;}

    public List<CartaPokemon_FernandaMolina_21668044> Evoluciones() {
        return Evoluciones;}

    public List<CartaEnergia_FernandaMolina_21668044> getEnergias() {
        return energias;}

    public int getDanoAcumulado() {
        return danoAcumulado;}

    public EstadoPokemon_FernandaMolina_21668044 getEstado() {
        return estado;}

    public int getTurnosEnJuego() {
        return turnosEnJuego;}

    public int getPsActual() {
        return carta.getPs() - danoAcumulado;}

    //metodos
    public void agregarEnergia(CartaEnergia_FernandaMolina_21668044 energia) {
        energias.add(energia);
    }

    public List<CartaEnergia_FernandaMolina_21668044> descartarEnergias(int cantidad) {
        List<CartaEnergia_FernandaMolina_21668044> descartadas = new ArrayList<>(energias.subList(0, cantidad));
        energias.subList(0, cantidad).clear();
        return descartadas;
    }

    public void aplicaDano(int cantidad) { danoAcumulado += cantidad;}

    public void cambiarEstado(EstadoPokemon_FernandaMolina_21668044 nuevoEstado) { estado = nuevoEstado;}

    public void seguirTurno() { turnosEnJuego++;}

    public void evolucionar(CartaPokemon_FernandaMolina_21668044 nuevaCarta) {
        Evoluciones.add(carta);
        carta = nuevaCarta;
        estado = EstadoPokemon_FernandaMolina_21668044.normal;
        turnosEnJuego = 0;}

    public boolean puedeCosto(List<Ataque_FernandaMolina_21668044.Costo> costo) {
        for (Ataque_FernandaMolina_21668044.Costo cantEnergia : costo) {

            //incolora paga a cualqueir tipo de energia
            if (!cantEnergia.getTipoEnergia().equals("Incolora")) {
                int disponibles = 0;
                for (CartaEnergia_FernandaMolina_21668044 energia : energias) {
                    if (energia.getNombre().equals(cantEnergia.getTipoEnergia())) {disponibles++; }
                }
                if (disponibles < cantEnergia.getCantidad()) {
                    return false;
                }
            }
        }

        int totalRequerido = 0;
        for (Ataque_FernandaMolina_21668044.Costo par : costo) { totalRequerido += par.getCantidad();}
        return energias.size() >= totalRequerido;
    }
}