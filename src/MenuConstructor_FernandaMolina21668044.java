import java.util.ArrayList;
import java.util.List;

public class MenuConstructor_FernandaMolina21668044 {

    private final Listados_FernandaMolina_21668044 listados;
    private final EntradaPlayer_FernandaMolina_21668044 lector;

    public MenuConstructor_FernandaMolina21668044(Listados_FernandaMolina_21668044 listados, EntradaPlayer_FernandaMolina_21668044 lector) {
        this.listados = listados;
        this.lector = lector;
    }

    public void crearCartaEnergia() {
        String expansion = lector.leerTexto("expansion: ");
        int numero = lector.leerEntero("numero: ");
        String nombre = lector.leerTipoEnergia("tipo de energia:");
        CartaEnergia_FernandaMolina_21668044 carta = new CartaEnergia_FernandaMolina_21668044(expansion, numero, nombre);

        listados.agregarCarta(carta);
        System.out.println("carta de energia creada con id " + carta.getId());
    }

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

    public void barajarMazo() {
        listados.listarMazos();
        int id = lector.leerEntero("id del mazo a barajar: ");
        Mazo_FernandaMolina_21668044 mazo =  listados.buscarMazoPorId(id);
        if (mazo == null) {
            System.out.println("no existe un mazo id:" + id );return;}
        mazo.barajar();
        System.out.println("mazo " + id + " barajado.");}
}
