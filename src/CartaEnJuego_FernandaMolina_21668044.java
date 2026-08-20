import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Representa la carta que el jugador esta jugando (puede ser activo o en banca)
 * Contiene danoAcumulado, estados, energias asignadas, turnos y evoluciones
 *
 * A diferenciar de {@link CartaPokemon_FernandaMolina_21668044} esta clase va actualizando
 * el estado de las cartas y solo existe durante la partida
 */
public class CartaEnJuego_FernandaMolina_21668044 {

    private static int contadorId = 0;
    private final int id;
    private CartaPokemon_FernandaMolina_21668044 carta;
    private final List<CartaPokemon_FernandaMolina_21668044> Evoluciones;
    private final List<CartaEnergia_FernandaMolina_21668044> energias;
    private int danoAcumulado;
    private EstadoPokemon_FernandaMolina_21668044 estado;
    private int turnosEnJuego;
    private boolean habilidadEsteTurno;
    private int turnoEstados;


    /**
     * Crea un nuevo pokemon a partir de una cartaPokemon basica, sin energia
     * sin danos, sin estados y 0 turnos
     * @param carta carta que entra al juego
     */
    public CartaEnJuego_FernandaMolina_21668044(CartaPokemon_FernandaMolina_21668044 carta) {
        this.id = contadorId++;
        this.carta = carta;
        this.Evoluciones = new ArrayList<>();
        this.energias = new ArrayList<>();
        this.danoAcumulado = 0;
        this.estado = EstadoPokemon_FernandaMolina_21668044.normal;
        this.turnosEnJuego = 0;
        this.habilidadEsteTurno = false;
        this.turnoEstados = 0;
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

    //flags para ayudar en usarHabilidadPokemon
    public boolean isHabilidadEsteTurno() {return habilidadEsteTurno;}
    public void marcaHabilidadUsada() {habilidadEsteTurno = true;}


    /**
     * Le asigna una carta a la cartaEnJuego (pokemon)
     * @param energia carta a asignar
     */
    public void agregarEnergia(CartaEnergia_FernandaMolina_21668044 energia) {
        energias.add(energia);
    }

    /**
     * Descarta las energias asignadas a un pokemon, quitandolas de energias del juego
     * Se utiliza al retirar un pokeon, en donde sus energias van a la pila de descarte
     * @param cantidad cantidad numerica de cartasEnergia a descartar
     * @return la lista de cartas de energia descartadas
     */
    public List<CartaEnergia_FernandaMolina_21668044> descartarEnergias(int cantidad) {
        List<CartaEnergia_FernandaMolina_21668044> descartadas = new ArrayList<>(energias.subList(0, cantidad));
        energias.subList(0, cantidad).clear();
        return descartadas;
    }

    /**
     * Apliar dano al pokemon en juego, se le acumula un dano el cual afecta a sus ps
     * (minimo 0)
     * @param cantidad cantidad numerica a restar de su vida
     */
    public void aplicaDano(int cantidad) { danoAcumulado += cantidad;}

    /**
     * Cambia el estado de un pokemon, esto se utiliza luego de ataques y habilidades
     * @param nuevoEstado estado nuevo a aplicar
     */
    public void cambiarEstado(EstadoPokemon_FernandaMolina_21668044 nuevoEstado) {
        estado = nuevoEstado;
        turnoEstados = 0;}

    /**
     * aumenta la cantidad de turnos que el pokemon lleva en juego,esto se utiliza cuando se
     * quiere evolucionar en donde el pokemon basico requiere minimo 1 turno de antiguedad
     */
    public void seguirTurno() { turnosEnJuego++;}

    /**
     * Caso de evolucionar un pokemon, el pokemon se reemplaza por el nuevo con mejores estadisticas
     * y/o mejores ataques/habilidades Y reiniciar el estado a normal del pokemon
     * El turno de juego de la cartaEnJuego es 0 al ser una nueva carta.
     * @param nuevaCarta la carta pokemon a la que evoluciona
     */
    public void evolucionar(CartaPokemon_FernandaMolina_21668044 nuevaCarta) {
        Evoluciones.add(carta);
        carta = nuevaCarta;
        estado = EstadoPokemon_FernandaMolina_21668044.normal;
        turnosEnJuego = 0;}

    /**
     * Verifica si es valido una accion (Retirada o ataque) el cual debe pagarse respecto a un costo
     * @param costo lista (cantidad, tipoEnergia) que se necesita
     * @return true en caso de que el pokemon tenga la energia suficiente para pagar el costo
     */
    public boolean puedeCosto(List<Ataque_FernandaMolina_21668044.Costo> costo) {
        for (Ataque_FernandaMolina_21668044.Costo cantEnergia : costo) {

            //incolora paga a cualquier tipo de energia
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

    /**
     * Cura dano acumulado, pero con la condicion de que el minimo de danoAcumulado es 0
     * @param cantidad cantidad numerica a curar
     */
    public void curar(int cantidad) {
        danoAcumulado = Math.max(0, danoAcumulado - cantidad);
    }

    /**
     * Verifica que el pokemon pueda actuar: atacar o retirarse debido a su estado
     * Un pokemon al estar dormido o paralizado no pueden hacer nada mas que recibir dano
     * @return true si puede actuar, falso caso contrario
     */
    public boolean puedeActuar() {
        return estado != EstadoPokemon_FernandaMolina_21668044.dormido && estado != EstadoPokemon_FernandaMolina_21668044.paralizado;}

    /**
     * En cada cambio de turno en la partida, si el pokemon tiene un estado distinto al normal se tira una moneda para
     * limpiarse el estado.
     * En el caso de mala suerte y que lleve 3 turnos afectados, se cura si o si del estado.
     */
    public void intentaCurarEstado() {
        if (estado == EstadoPokemon_FernandaMolina_21668044.normal) return;

        turnoEstados++;
        boolean seCura = new Random().nextBoolean();

        if (seCura || turnoEstados >= 3) {
            estado = EstadoPokemon_FernandaMolina_21668044.normal;
            turnoEstados = 0;}}
}