import java.util.ArrayList;
import java.util.List;

/**
 * Ayuda a la construccion de cartas, ataque y mazos.
 * Ya que solicita y lee los datos al jugador y los guarda en el listado {@link Listados_FernandaMolina_21668044}
 */
public class MenuConstructor_FernandaMolina21668044 {

    private final Listados_FernandaMolina_21668044 listados;
    private final EntradaPlayer_FernandaMolina_21668044 lector;

    /**
     * Constructor, conecta los listados junto al lector de entrada para facilitar metodos
     * @param listados catalogo de instancias
     * @param lector lee y valida respuestas del jugador
     */
    public MenuConstructor_FernandaMolina21668044(Listados_FernandaMolina_21668044 listados, EntradaPlayer_FernandaMolina_21668044 lector) {
        this.listados = listados;
        this.lector = lector;
    }

    /**
     * Preguntas para crear una carta de energia, pidiendo su expansion, numero y tipoEneergia.
     * Luego de estos datos se guardan en listados
     */
    public void crearCartaEnergia() {
        String expansion = lector.leerTexto("expansion: ");
        int numero = lector.leerEntero("numero: ");
        String nombre = lector.leerTipoEnergia("tipo de energia:");
        CartaEnergia_FernandaMolina_21668044 carta = new CartaEnergia_FernandaMolina_21668044(expansion, numero, nombre);

        listados.agregarCarta(carta);
        System.out.println("carta de energia creada con id " + carta.getId());
    }

    /**
     * Preguntas para crear un ataque, pidiendo su ataque, descripcion, dano (int), costo, cantidad y TipoEnergia.
     * Luego de estos datos se guardan en listados
     */
    public void crearAtaque() {
        String nombre = lector.leerTexto("Nombre del ataque: ");
        String descripcion = lector.leerTexto("Desc: ");
        int dano = lector.leerEntero("Dano: ");

        List<Ataque_FernandaMolina_21668044.Costo> costo = new ArrayList<>();
        int cantidadPares = lector.leerEntero("costo (1 si tiene): ");
        for (int i = 0; i < cantidadPares; i++) {

            int cantidad = lector.leerEntero("  cantidad: ");
            String tipoEnergia = lector.leerTipoCosto("  tipo de energia: ");
            costo.add(new Ataque_FernandaMolina_21668044.Costo(cantidad, tipoEnergia));
        }
        Efecto_FernandaMolina_21668044 efecto = new EfectoNoefect_FernandaMolina_21668044();
        Ataque_FernandaMolina_21668044 ataque = new Ataque_FernandaMolina_21668044(costo, nombre, descripcion, dano, efecto);
        listados.agregarAtaque(ataque);
        System.out.println("ataque creado con id " + ataque.getId());
    }

    /**
     * Preguntas para crear una carta pokemon, preguntando por sus atributos.
     * Luego de leerlos y validar que sean correctos se guardan en listados
     */
    public void crearCartaPokemon() {
        String expansion = lector.leerTexto("Expansion: ");
        int numero = lector.leerEntero("Numero: ");
        String nombre = lector.leerTexto("Nombre: ");
        String evolucionaDe = lector.leerTextoOVacio("evolucion de: ");
        int ps = lector.leerEntero("PS: ");
        String tipo = lector.leerTipoEnergia("Tipo: ");
        String debilidad = lector.leerTipoEnergiaopc("Debilidad: ");
        String resistencia = lector.leerTipoEnergiaopc("Resistencia: ");
        int costoRetirada = lector.leerEntero("Costo de retirada: ");
        boolean esEX = lector.leerBool("Es EX (s/n): ");

        listados.listarAtaques();
        int idHabilidad = lector.leerEntero("id de la habilidad (-1 si no tiene): ");
        Ataque_FernandaMolina_21668044 habilidad = idHabilidad == -1 ? null : listados.buscarAtaquePorId(idHabilidad);

        int maxAtaques = habilidad == null ? 3 : 2;
        List<Ataque_FernandaMolina_21668044> ataques = new ArrayList<>();

        int cantidadAtaques = lector.leerEntero("cuantos ataques tiene? (maximo " + maxAtaques + "): ");
        for (int i = 0; i < cantidadAtaques && i < maxAtaques; i++) {
            int idAtaque = lector.leerEntero(" id del ataque: ");
            Ataque_FernandaMolina_21668044 ataque = listados.buscarAtaquePorId(idAtaque);
            if (ataque != null) {
                ataques.add(ataque);
            } else {
                System.out.println("error");
            }
        }

        CartaPokemon_FernandaMolina_21668044 carta = new CartaPokemon_FernandaMolina_21668044(
                expansion, numero, nombre, evolucionaDe, ps, tipo, debilidad, resistencia, costoRetirada, esEX, habilidad, ataques);
        listados.agregarCarta(carta);
        System.out.println("carta pokemon creada con id " + carta.getId());
    }

    /**
     * Preguntas para crear una carta de entrenador y sus atributos
     * Luego de estos datos se guardan en listados
     */
    public void crearCartaEntrenador() {
        String expansion = lector.leerTexto("expansion: ");
        int numero = lector.leerEntero("num: ");
        String nombre = lector.leerTexto("nombre: ");
        String tipo = lector.leerTexto("tipo (objeto o entrenador): ");
        String texto = lector.leerTextoOVacio("desc: ");

        Efecto_FernandaMolina_21668044 efecto = new EfectoNoefect_FernandaMolina_21668044();
        CartaEntrenador_FernandaMolina_21668044 carta = new CartaEntrenador_FernandaMolina_21668044(expansion, numero, nombre, tipo, texto, efecto);
        listados.agregarCarta(carta);
        System.out.println("carta entrenador creada con id " + carta.getId());
    }

    /**
     * Permite que el jugador arme un mazo respecto las cartas y copias las que el desee.
     * Debe ser un mazo legal que cumpla las condiciones de 60 cartas, 4 copias identicas de Pokemon o Entrenador maximas
     * En caso de que no sea valido el mazo, se rechaza la creacion
     */
    public void crearMazo() {
        List<Carta_FernandaMolina_21668044> cartasMazo = new ArrayList<>();
        System.out.println("arme el mazo agregando cartas por id (deben ser 60 cartas).");
        boolean terminado = false;
        while (!terminado) {
            listados.listarCartas();
            int id = lector.leerEntero("id de carta (-1 para terminar): ");
            if (id == -1) {
                terminado = true;
                break;
            }
            Carta_FernandaMolina_21668044 carta =  listados.buscarCartaPorId(id);
            if (carta == null) {
                System.out.println("no existe una carta con ese id.");
                continue;
            }
            int cantidad = lector.leerEntero("cuantas copias agregar?: ");
            for (int i = 0; i < cantidad; i++) {
                cartasMazo.add(carta); }
            System.out.println("construyendo mazo: " + cartasMazo.size() + "/60 cartas.");}

        Mazo_FernandaMolina_21668044 mazo = Mazo_FernandaMolina_21668044.crear(cartasMazo);
        if(mazo ==null) {
            System.out.println("mazo invalido, no es posible crearlo");
            return;}
        listados.agregarMazo(mazo);
        System.out.println("mazo creado con id "+mazo.getId());}

    /**
     * Pide el id de un mazo que exista en el listado
     * para asi barajar sus cartas. Esto se utiliza al prepararJugador previo a iniciar una partida
     */
    public void barajarMazo() {
        listados.listarMazos();
        int id = lector.leerEntero("id del mazo a barajar: ");
        Mazo_FernandaMolina_21668044 mazo =  listados.buscarMazoPorId(id);
        if (mazo == null) {
            System.out.println("no existe un mazo id:" + id );return;}
        mazo.barajar();
        System.out.println("mazo " + id + " barajado.");}
}
