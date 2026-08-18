import java.util.ArrayList;
import java.util.List;

/**
 * Inventario de las cartas creadas dentro del juego.
 * Guarda y muestra las cartas, ataques y mazos creados. Listandolos tambien para que jugadores
 * puedan elegirlos incluirlos en sus juegos.
 */
public class Listados_FernandaMolina_21668044 {

    private final List<Carta_FernandaMolina_21668044> cartas = new ArrayList<>();
    private final List<Ataque_FernandaMolina_21668044> ataques = new ArrayList<>();
    private final List<Mazo_FernandaMolina_21668044> mazos = new ArrayList<>();

    public void agregarCarta(Carta_FernandaMolina_21668044 carta) {cartas.add(carta);}
    public void agregarAtaque(Ataque_FernandaMolina_21668044 ataque) {ataques.add(ataque);}
    public void agregarMazo(Mazo_FernandaMolina_21668044 mazo) {mazos.add(mazo);}

    public List<Carta_FernandaMolina_21668044> getCartas() {return cartas;}
    public List<Ataque_FernandaMolina_21668044> getAtaques() {return ataques;}
    public List<Mazo_FernandaMolina_21668044> getMazos() {return mazos;}

    /**
     * imprime en la consola un listado con todos los objetos creados
     * Los separa en categorias de cartas, ataques y mazos
     */
    public void listCatalogo() { listarCartas(); listarAtaques(); listarMazos();}

    public void listarCartas() {
        System.out.println("---cartas creadas---");
        for (Carta_FernandaMolina_21668044 carta : cartas) {
            System.out.println(carta.getId() + " - " + carta); } }

    public void listarAtaques() {
        System.out.println("---ataques creadas ---");
        for (Ataque_FernandaMolina_21668044 ataque : ataques) {
            System.out.println(ataque.getId() + " - " + ataque + ataque.getCosto()); } }

    public void listarMazos() {
        System.out.println("---mazos creados---");
        for (Mazo_FernandaMolina_21668044 mazo : mazos) {
            System.out.println(mazo.getId() + " - " + mazo.tamano() + " cartas"); } }


    /**
     * Busca un ataque guardado en base al identificador asignado
     * @param id numero identificador del ataque
     * @return objeto ataque o null en caso de error
     */
    public Ataque_FernandaMolina_21668044 buscarAtaquePorId(int id) {
        for (Ataque_FernandaMolina_21668044 ataque : ataques) {
            if (ataque.getId() == id) {
                return ataque; }} return null;}

    /**
     * Busca una carta guardada en base al identificador asignado
     * @param id numero identificador de la carta
     * @return objeto carta o null en caso de error
     */
    public Carta_FernandaMolina_21668044 buscarCartaPorId(int id) {
        for (Carta_FernandaMolina_21668044 carta : cartas) {
            if (carta.getId() == id) {
                return carta; }} return null; }

    /**
     * busca un mazo guardado en base al identificador asignado
     * @param id numero identificador del ataque
     * @return objeto ataque o null en caso de error
     */
    public Mazo_FernandaMolina_21668044 buscarMazoPorId(int id) {
        for (Mazo_FernandaMolina_21668044 mazo : mazos) {
            if (mazo.getId() == id) {
                return mazo; }} return null; }
}
