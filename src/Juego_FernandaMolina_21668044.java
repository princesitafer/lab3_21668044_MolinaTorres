import java.util.List;
import java.util.Random;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * Representa la partida. Se encarga de verificar acciones, modificar a los jugadores y
 * sus atributos y verifica constantemente si alguien ha ganado o no.
 */
public class Juego_FernandaMolina_21668044 {

    //atributoos
    private final Jugador_FernandaMolina_21668044 jugador1;
    private final Jugador_FernandaMolina_21668044 jugador2;
    private Jugador_FernandaMolina_21668044 jugadorActual;
    private boolean energiaUsadaEsteTurno;
    private boolean partidarioUsadoEsteTurno;
    private boolean cartaRobadaEsteTurno;
    private boolean terminado;
    private String mensajeFinal;
    private boolean accionTurno;

    /**
     * Inicia una partida, con 2 jugadores
     * @param jugador1 nombre del primer jugador
     * @param jugador2 nombre del segundo jugador
     * @param jugadorInicial jugador el cual inicia el turno (el primero en accionar)
     */
    Juego_FernandaMolina_21668044(Jugador_FernandaMolina_21668044 jugador1, Jugador_FernandaMolina_21668044 jugador2, Jugador_FernandaMolina_21668044 jugadorInicial) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.jugadorActual = jugadorInicial;
        this.energiaUsadaEsteTurno = false;
        this.partidarioUsadoEsteTurno = false;
        this.cartaRobadaEsteTurno = false;
        this.terminado = false;
        this.mensajeFinal = null;
        this.accionTurno = false;}

    // getters
    public Jugador_FernandaMolina_21668044 getJugador1() {return jugador1;}
    public Jugador_FernandaMolina_21668044 getJugador2() {return jugador2;}
    public Jugador_FernandaMolina_21668044 getJugadorActual() {return jugadorActual;}
    public Jugador_FernandaMolina_21668044 getRival() {return jugadorActual == jugador1 ? jugador2 : jugador1;}
    public boolean EnergiaUsadaEsteTurno() {return energiaUsadaEsteTurno;}
    public boolean PartidarioUsadoEsteTurno() {return partidarioUsadoEsteTurno;}
    public boolean CartaRobadaEsteTurno() {return cartaRobadaEsteTurno;}
    public boolean Terminado() {return terminado;}
    public String getMensajeFinal() {return mensajeFinal;}
    public boolean accionTurno(){return accionTurno;}

    //setters
    public void marcarEnergiaUsada() {energiaUsadaEsteTurno = true;}
    public void marcarPartidarioUsado() {partidarioUsadoEsteTurno = true;}
    public void marcarCartaRobada() {cartaRobadaEsteTurno = true;}

    /**
     * Termina el turno del jugador actual y le pasa el control al otro jugador.
     * Va aumentando el contador.
     */
    public void pasarTurno() {
        jugadorActual = getRival();
        energiaUsadaEsteTurno = false;
        partidarioUsadoEsteTurno = false;
        cartaRobadaEsteTurno = false;
        accionTurno = false;

        intentarCurar(jugador1);
        intentarCurar(jugador2);

        if (jugadorActual.getActivo() != null) {
            jugadorActual.getActivo().seguirTurno();
        }
        for (CartaEnJuego_FernandaMolina_21668044 pokemon : jugadorActual.getBanca()) { pokemon.seguirTurno();
        }}


    /**
     * Verifica si el juego cumple con la bandera (true) al cumplir con una condicion
     * la cual permite que se termine y mostra el mensaje.
     * ejemplo "Jugador 1 ha ganado ya que se ha ganado todos sus premios"
     * @param mensaje mensaje a mostrar
     */
    public void terminarJuego(String mensaje) {
        terminado = true;
        mensajeFinal = mensaje;}

    /**
     * Inicia el juego, verifica que ambos jugadores esten preparados por medio
     * de {@link #prepararJugador(String, Mazo_FernandaMolina_21668044)} y por medio
     * de random, de manera aleatoria se escoge quien tendra el primer turno para accionar
     * @param mazo1 mazo del jugador 1
     * @param mazo2 mazo del jugador 2
     * @return tda juego listo para comenzar
     */
    public static Juego_FernandaMolina_21668044 iniciar(Mazo_FernandaMolina_21668044 mazo1, Mazo_FernandaMolina_21668044 mazo2) {
        Jugador_FernandaMolina_21668044 jugador1 = prepararJugador("Jugador 1", mazo1);
        Jugador_FernandaMolina_21668044 jugador2 = prepararJugador("Jugador 2", mazo2);

        Random random = new Random();Jugador_FernandaMolina_21668044 jugadorInicial = random.nextBoolean() ? jugador1 : jugador2;
        return new Juego_FernandaMolina_21668044(jugador1, jugador2, jugadorInicial);}

    /**
     * Prepara a los jugadores, reparte cartas, baraja sus mazos, verifica validez en mazos,
     * se les establecen premio.
     * @param nombre nombre del jugador
     * @param mazo mazo del jugador
     * @return jugador listo (validado)
     */
    private static Jugador_FernandaMolina_21668044 prepararJugador(String nombre, Mazo_FernandaMolina_21668044 mazo) {
        List<Carta_FernandaMolina_21668044> mano;
        do {
            mazo.barajar();
            mano = mazo.robar(7);
        if (!tienePokemonBasico(mano)) {
            mazo.devolverCartas(mano); }}

        while (!tienePokemonBasico(mano)) ;
        List<Carta_FernandaMolina_21668044> premios = mazo.robar(6);
        return new Jugador_FernandaMolina_21668044(nombre, mano, mazo, premios);
    }

    /**
     * Metodo el cual verifica que la lista de cartas contenga un pokemon basico para
     * que pueda ser jugador, esto es clave para la validez de un mazo (1 basico minimo)
     * @param cartas lista de cartas a revisar
     * @return true en caso de contener pokemon basico, caso contrario es false
     */
    private static boolean tienePokemonBasico(List<Carta_FernandaMolina_21668044> cartas) {
        for (Carta_FernandaMolina_21668044 carta : cartas) {
            if (carta instanceof CartaPokemon_FernandaMolina_21668044) {
                CartaPokemon_FernandaMolina_21668044 pokemon = (CartaPokemon_FernandaMolina_21668044) carta;
                if (pokemon.esBasico()) {return true; }}}
        return false; }

    /**
     * Facilita visualmente el juego para jugadores, muestra el estado actual de la partida
     * Mostrando informacion detallada de cada jugador
     * @return cadena de texto lista para imprimirse en la consola
     */
    public String mostrarJuego() {
        StringBuilder sb = new StringBuilder();
        sb.append("-----------------------------\n");
        sb.append("¡¡¡ES TURNO DE ").append(jugadorActual.getNombre()).append("!!!!\n\n");
        sb.append(formatearJugador(jugador1, jugador1 == jugadorActual));
        sb.append(formatearJugador(jugador2, jugador2 == jugadorActual));
        sb.append("-----------------------------");
        return sb.toString();
    }

    /**
     * Muestra visualmente las caracteristicas de la zona de juego de un jugador,
     * mostrando su cartas en mano, activos,cantidad de premios, cantidad en la pila de descarte, entre otras.
     * Para evitar trampas, un jugador solo puede ver sus cartas, por lo que cuando no es el turno del jugador,
     * las cartas se ocultan y solamente se ve la cantidad que tiene
     * @param jugador jugador del cual se le mostraran sus datos
     * @param esTurnoActual true si es el turno del jugador (revela las cartas), si no solo sale la cantidad
     * @return cadena de texto con toda la informacion
     */
    private static String formatearJugador(Jugador_FernandaMolina_21668044 jugador, boolean esTurnoActual) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- ").append(jugador.getNombre()).append(" ---\n");

        sb.append("activo: ").append(formatearPokemonEnJuego(jugador.getActivo())).append("\n");

        sb.append("banca:");
        if (jugador.getBanca().isEmpty()) {
            sb.append(" vacia");
        } else {
            for (CartaEnJuego_FernandaMolina_21668044 pokemon : jugador.getBanca()) {
                sb.append("\n  - ").append(formatearPokemonEnJuego(pokemon));}}
        sb.append("\n");

        sb.append("mano: ");
        if (esTurnoActual) {
            List<Carta_FernandaMolina_21668044> mano = jugador.getMano();
            if (mano.isEmpty()) {
                sb.append("vacia");
            } else {
                for (int i = 0; i < mano.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");} sb.append(mano.get(i).getNombre());}}

        } else {
            sb.append(jugador.getMano().size()).append(" cartas");
        }
        sb.append("\n");

        sb.append("premios: ").append(jugador.getPremios().size()).append("\n");
        sb.append("mazo: ").append(jugador.getMazo().tamano()).append(" cartas\n");

        sb.append("descarte:");
        if (jugador.getDescarte().isEmpty()) {
            sb.append(" vacio");
        } else {
            for (Carta_FernandaMolina_21668044 carta : jugador.getDescarte()) {
                sb.append(" ").append(carta.getNombre());}}

        sb.append("\n\n");
        return sb.toString();
    }

    /**
     * Genera cadena de texto con las estadisticas detalladas del pokemon que esta en el campo activo,
     * mostrando su vida, energias asignaas,debilidades, resistencias, estado y su estapa (vacio o evolucion)
     * @param pokemon pokemon el cual esta activo
     * @return cadena de texto con la informacion
     */
    private static String formatearPokemonEnJuego(CartaEnJuego_FernandaMolina_21668044 pokemon) {
        if (pokemon == null) {
            return "ninguno";}

        CartaPokemon_FernandaMolina_21668044 carta = pokemon.getCarta();
        String etapa = carta.esBasico() ? "basico" : "evolucion";
        String debilidad = carta.getDebilidad() == null ? "ninguna" : carta.getDebilidad();
        String resistencia = carta.getResistencia() == null ? "ninguna" : carta.getResistencia();

        Map<String, Integer> conteoEnergias = new HashMap<>();
        for (CartaEnergia_FernandaMolina_21668044 energia : pokemon.getEnergias()) {
            conteoEnergias.merge(energia.getNombre(), 1, Integer::sum);
        }
        StringBuilder energiasStr = new StringBuilder();
        for (Map.Entry<String, Integer> entrada : conteoEnergias.entrySet()) {
            if (energiasStr.length() > 0) {
                energiasStr.append(", ");
            }
            energiasStr.append(entrada.getKey()).append(" x").append(entrada.getValue());
        }
        if (energiasStr.length() == 0) {
            energiasStr.append("ninguna");
        }

        return carta.getNombre() + " [" + carta.getTipo() + " | " + etapa + "] - PS: "
                + pokemon.getPsActual() + "/" + carta.getPs()
                + " | debilidad: " + debilidad
                + " | resistencia: " + resistencia
                + " | energias: " + energiasStr
                + " | estado: " + pokemon.getEstado();}

    /**
     * Metodo el cual verifica la validez de jugar un pokemon y mandarlo a banca (debe ser basico,
     * que haya espacio en banca y debe estar en la mano del jugador)
     * Si es posible, la carta se descarta de la mano y cuenta como una accion dentro del turno
     * @param carta cartaPokemon que se quiere poner en banca
     * @return true en caso de que se pueda agregar a banca, falso en caso contrario
     */
    public boolean jugarABanca(CartaPokemon_FernandaMolina_21668044 carta) {
        if (carta == null || !carta.esBasico()) {return false;}

        if (!jugadorActual.getMano().contains(carta)) {return false;}

        CartaEnJuego_FernandaMolina_21668044 nuevoEnJuego = new CartaEnJuego_FernandaMolina_21668044(carta);
        boolean agregado = jugadorActual.agregarABanca(nuevoEnJuego);
        if (!agregado) {return false;}

        jugadorActual.quitarDeMano(carta);
        accionTurno = true;
        return true;}


    /**
     * Metodo el cual un pokemon pasa a activo. Para esto debe estar en banca.
     * Al ser valido esta jugada, el pokemon se descarta de banca y aparece como activo y como CartaEnJuego,
     * en el cual por medio de {@link #formatearPokemonEnJuego(CartaEnJuego_FernandaMolina_21668044)} se muestra
     * su informacion de manera detallada.
     * @param pokemonBanca pokemon el cual se quiere colocar activo
     * @return true en caso de que sea valido el movimiento, caso contrario es falso.
     */
    public boolean cambiarPokemonActivo(CartaEnJuego_FernandaMolina_21668044 pokemonBanca) {
        if (pokemonBanca == null || !jugadorActual.getBanca().contains(pokemonBanca)) {
            return false;}

        CartaEnJuego_FernandaMolina_21668044 activoActual = jugadorActual.getActivo();
        if (activoActual != null) {
            if (!activoActual.puedeActuar()) {return false;} //si esta dormido o paralizado no puede retirarse
            int costoRetirada = activoActual.getCarta().getCostoRetirada();
            if (activoActual.getEnergias().size() < costoRetirada) {
                return false;}

            List<CartaEnergia_FernandaMolina_21668044> descartadas = activoActual.descartarEnergias(costoRetirada);
            for (CartaEnergia_FernandaMolina_21668044 energia : descartadas) {
                jugadorActual.agregarADescarte(energia);}}

        jugadorActual.quitarDeBanca(pokemonBanca);
        if (activoActual != null) {
            jugadorActual.agregarABanca(activoActual);}

        jugadorActual.setActivo(pokemonBanca);
        accionTurno = true;
        return true;}


    /**
     * Metodo para sacar carta de la baraja del mismo jugador.
     * Para que pueda ser valido este movimiento debe ser la primera accion del turno.
     * Solamente se puede robar 1 por turno, al validar esta se agrega una nueva carta a la mano y se
     * descarta 1 de la baraja.
     * Si el jugador no puede sacar cartas ya que se ha quedado con 0 en su baraja, este gana el juego.
     * llamando a {@link #terminarJuego(String)} y despliegando el mensaje final
     * @return carta sacada de la baraja
     */
    public Carta_FernandaMolina_21668044 robaCarta() {
        if (cartaRobadaEsteTurno || accionTurno) { return null;}

        Mazo_FernandaMolina_21668044 mazo = jugadorActual.getMazo();
        if (mazo.estaVacio()) {
            marcarCartaRobada();
            accionTurno = true;
            terminarJuego(getRival().getNombre() + " ha ganado porque " + jugadorActual.getNombre()  + " se quedo sin cartas en su baraja.");
            return null;}

        List<Carta_FernandaMolina_21668044> robadas = mazo.robar(1);
        Carta_FernandaMolina_21668044 carta = robadas.get(0);
        jugadorActual.agregarAMano(carta);
        marcarCartaRobada();
        accionTurno = true;
        return carta;
    }

    /**
     * Metodo para asignarle una carta de energia a un pokemon (puede estar en banca o activo). Solamente se puede
     * asignar 1 energia por turno. En caso de asignarla se descarta de la mano y se visualiza en la
     * informacion del pokemon gracias a {@link #formatearPokemonEnJuego(CartaEnJuego_FernandaMolina_21668044)}
     * @param energia carta de energia a asignar
     * @param pokemonDestino pokemon al cual se le quiere asignar la energia
     * @return true si es valido el movimiento, caso contrario es false
     */
    public boolean usarCartaEnergia(CartaEnergia_FernandaMolina_21668044 energia, CartaEnJuego_FernandaMolina_21668044 pokemonDestino) {
        if (energiaUsadaEsteTurno) {return false;}

        if (energia == null || pokemonDestino == null) {return false;}
        if (!jugadorActual.getMano().contains(energia)) {return false;}

        boolean esActivo = pokemonDestino == jugadorActual.getActivo();
        boolean esDeBanca = jugadorActual.getBanca().contains(pokemonDestino);
        if (!esActivo && !esDeBanca) {return false;}

        pokemonDestino.agregarEnergia(energia);
        jugadorActual.quitarDeMano(energia);
        marcarEnergiaUsada();
        accionTurno = true;
        return true; }

    /**
     * Metodo para evolucionar el pokemon (activo o en banca) utilizando una carta de la mano.
     * Para que esta accion sea valida, la carta debe ser la evolucion del pokemonDestino (pokemon que ya ha entrado
     * al juego), y el pokemonDestino debe tener una antiguedad de 1 turno en juego.
     * @param cartaEvolucion carta evolucion (carta remplazante)
     * @param pokemonDestino carta basica (pokemon en juego) el cual sera reemplazado/recibira la evolucion
     * @return true si la evolucion se aplico, false en caso contrario
     */
    public boolean evolucionar(CartaPokemon_FernandaMolina_21668044 cartaEvolucion, CartaEnJuego_FernandaMolina_21668044 pokemonDestino) {
        if (cartaEvolucion == null || pokemonDestino == null) {return false;}

        boolean esActivo = pokemonDestino == jugadorActual.getActivo();
        boolean esDeBanca = jugadorActual.getBanca().contains(pokemonDestino);
        if (!esActivo && !esDeBanca) {return false;}

        if (!jugadorActual.getMano().contains(cartaEvolucion)) {return false;}
        if (pokemonDestino.getTurnosEnJuego() < 1) { return false;}

        String evolucionaDe = cartaEvolucion.getEvolucionaDe();
        if (evolucionaDe == null || !evolucionaDe.equals(pokemonDestino.getCarta().getNombre())) {return false;}

        pokemonDestino.evolucionar(cartaEvolucion);
        jugadorActual.quitarDeMano(cartaEvolucion);
        accionTurno = true;
        return true;
    }

    /**
     * Metodo en el que se ocupa una carta de entrenador de la mano.
     * Se puede usar 1 carta de partidario por turno y las de objeto no tienen limite, se utilizan por
     * medio de un efecto
     * @param carta carta a utilizar
     * @param argsExtras argumentos extras que se pueden necesitar dependiendo del objeto (si necesita un pokemon, una lista de cartas, etc)
     * @return true si la carta se utiliza exitosamente, o false en caso contrario
     */
    public boolean usarCartaEntrenador(CartaEntrenador_FernandaMolina_21668044 carta, List<Object> argsExtras) {
        if (carta == null) {return false;}
        if (!jugadorActual.getMano().contains(carta)) {return false;}
        if (carta.getTipo().equals("partidario") && partidarioUsadoEsteTurno) {return false;}

        jugadorActual.quitarDeMano(carta);
        jugadorActual.agregarADescarte(carta);
        if (carta.getTipo().equals("partidario")) {
            marcarPartidarioUsado();
        }

        carta.getEfecto().ejecutar(this, argsExtras);
        accionTurno = true;
        return true; }

    /**
     * Metodo el cual revisa la validez de usar una habilidad de un pokemon en juego(puede estar activo
     * o en banca) y la cual aplica un efecto
     * @param pokemon pokemon el cual posee la habilidad(es)
     * @param argsAdicionales argumentos adicionales (efecto)
     * @return true en caso de que sea valido aplicar la habilidad, en caso contrario es falso
     */
    public boolean usarHabilidadPokemon(CartaEnJuego_FernandaMolina_21668044 pokemon, List<Object> argsAdicionales) {
        if (pokemon == null) {return false;}

        boolean esActivo = pokemon == jugadorActual.getActivo();
        boolean esDeBanca = jugadorActual.getBanca().contains(pokemon);
        if (!esActivo && !esDeBanca) {return false;}

        Ataque_FernandaMolina_21668044 habilidad = pokemon.getCarta().getHabilidad();
        if (habilidad == null) {return false;}
        if (pokemon.isHabilidadEsteTurno()) {return false;}

        habilidad.getEfecto().ejecutar(this, argsAdicionales);
        pokemon.marcaHabilidadUsada();
        accionTurno = true;
        return true;
    }

    /**
     * Metodo el cual aplica los efectos al finalizar el turno (aplica dano a un pokemon envenenado)
     * Si el dano derriba al pokemon, debe llevarlo al descarte y tomar acciones posteriores (tomar un premio,
     * revisar condiciones de victoria)
     * @param jugador jugador que tiene el pokemon activo con un estado diferente al normal
     */
    private void aplicarEfectosTurno(Jugador_FernandaMolina_21668044 jugador) {
        CartaEnJuego_FernandaMolina_21668044 activo = jugador.getActivo();
        if (activo == null) {return;}

        if (activo.getEstado() == EstadoPokemon_FernandaMolina_21668044.envenenado) {
            activo.aplicaDano(10);
            System.out.println(activo.getCarta().getNombre() + " sufre 10 de dano por veneno.");

            if (activo.getPsActual() <= 0) {manejaPokeDerribado(jugador, activo);}}}

    /**
     * Metodo para pokemon dormidos y paralizados. En el cual muestra y ayuda visualmente
     * a los jugadores acerca de si se curan/despiertan de su estado.
     * @param jugador jugador el cual tiene un pokemon activo con un estado alterado
     */
    private void aplicarEfectosInicioTurno(Jugador_FernandaMolina_21668044 jugador) {
        CartaEnJuego_FernandaMolina_21668044 activo = jugador.getActivo();
        if (activo == null) {return;}

        if (activo.getEstado() == EstadoPokemon_FernandaMolina_21668044.paralizado) {
            activo.cambiarEstado(EstadoPokemon_FernandaMolina_21668044.normal);
            System.out.println(activo.getCarta().getNombre() + " ya no esta paralizado.");
        } else if (activo.getEstado() == EstadoPokemon_FernandaMolina_21668044.dormido) {

            if (new Random().nextBoolean()) {
                activo.cambiarEstado(EstadoPokemon_FernandaMolina_21668044.normal);
                System.out.println(activo.getCarta().getNombre() + " se ha despertado!");

            } else {System.out.println(activo.getCarta().getNombre() + " sigue dormido.");}}}

    /**
     * Metodo que como dice su nombre, maneja el derribo de un pokemon, lo saca del juego y lo manda al descarte a el y sus
     * energias y le da los respectivos premios al rival
     * Checa condiciones de victoria
     * @param jugadorAfectado el jugador dueno del pokemon derribado
     * @param pokemon pokemon derribado
     */
    private void manejaPokeDerribado(Jugador_FernandaMolina_21668044 jugadorAfectado, CartaEnJuego_FernandaMolina_21668044 pokemon) {
        Jugador_FernandaMolina_21668044 rival = jugadorAfectado == jugador1 ? jugador2 : jugador1;

        System.out.println("El" + pokemon.getCarta().getNombre() + " del " + jugadorAfectado.getNombre() + " fue derribado");

        jugadorAfectado.agregarADescarte(pokemon.getCarta());
        for (CartaEnergia_FernandaMolina_21668044 energia : pokemon.getEnergias()) { jugadorAfectado.agregarADescarte(energia);}

        if (pokemon == jugadorAfectado.getActivo()) { jugadorAfectado.setActivo(null);}
        else { jugadorAfectado.quitarDeBanca(pokemon);}

        int cantidadPremios = pokemon.getCarta().esEX() ? 2 : 1; rival.tomarPremios(cantidadPremios);

        if (rival.getPremios().isEmpty()) { terminarJuego(rival.getNombre() + " ha ganado, se quedo sin premios por retirar");return;}

        if (jugadorAfectado.getActivo() == null && jugadorAfectado.getBanca().isEmpty()) {
            terminarJuego(rival.getNombre() + " ha ganado " + jugadorAfectado.getNombre() + " se quedo sin pokemon en juego");}
    }

    /**
     * ejecuta ataque del pokemon activo hacia el pokemon activo del rival. Debe verificar si puede actuar
     * debido a su estado y que el ataque le pertenezca y pueda costearlo.
     * Si es debilidad se duplica el dano, si es resistencia es -30 puntos.
     * @param ataque ataque a utilizar
     * @return true si el ataque se realiza, false caso contrario
     */
    public boolean atacar(Ataque_FernandaMolina_21668044 ataque) {
        CartaEnJuego_FernandaMolina_21668044 atacante = jugadorActual.getActivo();
        CartaEnJuego_FernandaMolina_21668044 defensor = getRival().getActivo();

        if (atacante == null || defensor == null || ataque == null) {return false;}
        if (!atacante.getCarta().getAtaques().contains(ataque)) {return false;}
        if (!atacante.puedeActuar()) {return false;}
        if (!atacante.puedeCosto(ataque.getCosto())) {return false;}

        int dano = ataque.getDano();
        String tipoAtacante = atacante.getCarta().getTipo();
        String debilidadDefensor = defensor.getCarta().getDebilidad();
        String resistenciaDefensor = defensor.getCarta().getResistencia();

        if (tipoAtacante.equals(debilidadDefensor)) {dano *= 2;}
        if (tipoAtacante.equals(resistenciaDefensor)) {dano -= 30;}
        if (dano < 0) {dano = 0;}

        defensor.aplicaDano(dano);
        System.out.println(atacante.getCarta().getNombre() + " uso " + ataque.getNombre() + "y le hizo " + dano + " de dano a " + defensor.getCarta().getNombre() + ".");

        if (ataque.getEfecto() != null) {
            List<Object> args = new ArrayList<>();
            args.add(defensor);
            ataque.getEfecto().ejecutar(this, args);}

        accionTurno = true;

        if (defensor.getPsActual() <= 0) {manejaPokeDerribado(getRival(), defensor);}

        if (!terminado) {pasarTurno();}
        return true;}


    /**
     * Metodo el cual luego de cada turno, intenta curar a un pokemon de su estado afectante
     * El cual es de manera aleatoria hasta el 3er turno (donde debe curarse si o si)
     * @param jugador jugador del pokemon con estado alterado
     */
    private void intentarCurar(Jugador_FernandaMolina_21668044 jugador) {
        CartaEnJuego_FernandaMolina_21668044 activo = jugador.getActivo();
        if (activo != null) {activo.intentaCurarEstado();}}

}
