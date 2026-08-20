import java.util.ArrayList;
import java.util.List;

/**
 * Mazo de prueba. Facilita en {@link Main} para ejecutar una partida sin necesidad de crear instancias
 * (cartas, ataques, mazos) y comenzar de inmediato con una opcion del menu.
 * Siendo el mazo 1 de fuego y rayo
 * Siendo el mazo 2 de agua y psiquico
 */
public class MazoPrueba_FernandaMolina_21668044 {
    public static Juego_FernandaMolina_21668044 crear2mazos(Listados_FernandaMolina_21668044 listados) {
        //ataques
        List<Ataque_FernandaMolina_21668044.Costo> costoImpactrueno = new ArrayList<>();

        costoImpactrueno.add(new Ataque_FernandaMolina_21668044.Costo(1, "Rayo"));
        Ataque_FernandaMolina_21668044 impactrueno = new Ataque_FernandaMolina_21668044(costoImpactrueno, "Impactrueno", "ataque electrico", 10, new EfectoNoefect_FernandaMolina_21668044());

        List<Ataque_FernandaMolina_21668044.Costo> costoRayo = new ArrayList<>();
        costoRayo.add(new Ataque_FernandaMolina_21668044.Costo(1, "Rayo"));
        costoRayo.add(new Ataque_FernandaMolina_21668044.Costo(1, "Incolora"));

        Ataque_FernandaMolina_21668044 rayo = new Ataque_FernandaMolina_21668044(costoRayo, "Rayo", "Descarga electrica", 60, new EfectoNoefect_FernandaMolina_21668044());

        List<Ataque_FernandaMolina_21668044.Costo> costoAscuas = new ArrayList<>();
        costoAscuas.add(new Ataque_FernandaMolina_21668044.Costo(1, "Fuego"));
        Ataque_FernandaMolina_21668044 ascuas = new Ataque_FernandaMolina_21668044(costoAscuas, "Ascuas", "fuego", 10, new EfectoNoefect_FernandaMolina_21668044());

        List<Ataque_FernandaMolina_21668044.Costo> costoLanzallamas = new ArrayList<>();
        costoLanzallamas.add(new Ataque_FernandaMolina_21668044.Costo(1, "Fuego"));
        costoLanzallamas.add(new Ataque_FernandaMolina_21668044.Costo(1, "Incolora"));
        Ataque_FernandaMolina_21668044 lanzallamas = new Ataque_FernandaMolina_21668044(costoLanzallamas, "Lanzallamas", "¡Llamen a los bomberos!", 70, new EfectoNoefect_FernandaMolina_21668044());

        List<Ataque_FernandaMolina_21668044.Costo> costoPistolaAgua = new ArrayList<>();
        costoPistolaAgua.add(new Ataque_FernandaMolina_21668044.Costo(1, "Agua"));
        Ataque_FernandaMolina_21668044 pistolaAgua = new Ataque_FernandaMolina_21668044(costoPistolaAgua, "Pistola de Agua", "Chorrito de agua", 20, new EfectoNoefect_FernandaMolina_21668044());

        List<Ataque_FernandaMolina_21668044.Costo> costoHidrobomba = new ArrayList<>();
        costoHidrobomba.add(new Ataque_FernandaMolina_21668044.Costo(2, "Agua"));
        costoHidrobomba.add(new Ataque_FernandaMolina_21668044.Costo(1, "Incolora"));
        Ataque_FernandaMolina_21668044 hidrobomba = new Ataque_FernandaMolina_21668044(costoHidrobomba, "Hidrobomba", "¿LISTOS PARA EL BANO?", 80, new EfectoNoefect_FernandaMolina_21668044());

        List<Ataque_FernandaMolina_21668044.Costo> costoConfusion = new ArrayList<>();
        costoConfusion.add(new Ataque_FernandaMolina_21668044.Costo(1, "Psiquica"));
        Ataque_FernandaMolina_21668044 confusion = new Ataque_FernandaMolina_21668044(costoConfusion, "Confusion", "Ataque psiquico leve", 20, new EfectoNoefect_FernandaMolina_21668044());

        List<Ataque_FernandaMolina_21668044.Costo> costoPsicorayo = new ArrayList<>();
        costoPsicorayo.add(new Ataque_FernandaMolina_21668044.Costo(2, "Psiquica"));
        Ataque_FernandaMolina_21668044 psicorayo = new Ataque_FernandaMolina_21668044(costoPsicorayo, "Psicorayo", "El mentalista D:", 60, new EfectoNoefect_FernandaMolina_21668044());


        //HABILIDADES

        Ataque_FernandaMolina_21668044 hipnosis = new Ataque_FernandaMolina_21668044( new ArrayList<>(), "Hipnosis", "Duerme al pokemon objetivo", 0, new EfectoAplicarEstado_FernandaMolina_21668044(EstadoPokemon_FernandaMolina_21668044.dormido));
        Ataque_FernandaMolina_21668044 paralizar = new Ataque_FernandaMolina_21668044( new ArrayList<>(), "Paralizar", "Paraliza al pokemon objetivo", 0, new EfectoAplicarEstado_FernandaMolina_21668044(EstadoPokemon_FernandaMolina_21668044.paralizado));
        Ataque_FernandaMolina_21668044 envenenar = new Ataque_FernandaMolina_21668044( new ArrayList<>(), "Envenenar", "Envenena al pokemon objetivo", 0, new EfectoAplicarEstado_FernandaMolina_21668044(EstadoPokemon_FernandaMolina_21668044.envenenado));

        // MAGNETON
        List<Ataque_FernandaMolina_21668044> ataquesMagneton = new ArrayList<>();
        ataquesMagneton.add(rayo);
        CartaPokemon_FernandaMolina_21668044 magneton = new CartaPokemon_FernandaMolina_21668044("Base", 82, "Magneton", null, 70, "Rayo", "Lucha", null, 1, false, paralizar, ataquesMagneton);

        // CHARIZARD ED
        List<Ataque_FernandaMolina_21668044> ataquesCharizard = new ArrayList<>();
        ataquesCharizard.add(lanzallamas);
        CartaPokemon_FernandaMolina_21668044 charizardEX = new CartaPokemon_FernandaMolina_21668044("Base", 6, "Charizard EX", "Charmeleon", 150, "Fuego", "Agua", null, 2, true, null, ataquesCharizard);

        //DROWSE
        List<Ataque_FernandaMolina_21668044> ataquesDrowzee = new ArrayList<>();
        ataquesDrowzee.add(confusion);
        CartaPokemon_FernandaMolina_21668044 drowzee = new CartaPokemon_FernandaMolina_21668044("Base", 98, "Drowzee", null, 70, "Psiquica", "Oscura", null, 1, false, hipnosis, ataquesDrowzee);

        //BLASTOIS EX
        List<Ataque_FernandaMolina_21668044> ataquesBlastoise = new ArrayList<>();
        ataquesBlastoise.add(hidrobomba);
        CartaPokemon_FernandaMolina_21668044 blastoiseEX = new CartaPokemon_FernandaMolina_21668044("Base", 9, "Blastoise EX", "Wartortle", 150, "Agua", "Rayo", null, 2, true, null, ataquesBlastoise);
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        // cartas mazo 1
        List<Ataque_FernandaMolina_21668044> ataquesPikachu = new ArrayList<>();ataquesPikachu.add(impactrueno);
        CartaPokemon_FernandaMolina_21668044 pikachu = new CartaPokemon_FernandaMolina_21668044("Base", 25, "Pikachu", null, 60, "Rayo", "Lucha", null, 1, false, null, ataquesPikachu);

        List<Ataque_FernandaMolina_21668044> ataquesRaichu = new ArrayList<>();ataquesRaichu.add(rayo);
        CartaPokemon_FernandaMolina_21668044 raichu = new CartaPokemon_FernandaMolina_21668044("Base", 26, "Raichu", "Pikachu", 90, "Rayo", "Lucha", null, 2, false, null, ataquesRaichu);

        List<Ataque_FernandaMolina_21668044> ataquesCharmander = new ArrayList<>();ataquesCharmander.add(ascuas);
        CartaPokemon_FernandaMolina_21668044 charmander = new CartaPokemon_FernandaMolina_21668044("Base", 46, "Charmander", null, 60, "Fuego", "Agua", null, 1, false, null, ataquesCharmander);

        List<Ataque_FernandaMolina_21668044> ataquesCharmeleon = new ArrayList<>();ataquesCharmeleon.add(lanzallamas);
        CartaPokemon_FernandaMolina_21668044 charmeleon = new CartaPokemon_FernandaMolina_21668044("Base", 47, "Charmeleon", "Charmander", 90, "Fuego", "Agua", null, 2, false, null, ataquesCharmeleon);

        CartaEntrenador_FernandaMolina_21668044 pokeBall = new CartaEntrenador_FernandaMolina_21668044("Base", 100, "Poke Ball", "objeto", "Roba una carta pokemon de tu mazo", new EfectoPokeball_FernandaMolina_21668044());

        CartaEntrenador_FernandaMolina_21668044 pocion = new CartaEntrenador_FernandaMolina_21668044("Base", 101, "Pocion", "objeto", "Cura 30 de dano a un Pokemon", new EfectoCura_FernandaMolina_21668044(30));
        CartaEntrenador_FernandaMolina_21668044 profesorOak = new CartaEntrenador_FernandaMolina_21668044("Base", 88, "Profesor Oak", "partidario", "Descarta tu mano y roba 7 nuevas cartas", new EfectoProfeOak_FernandaMolina_21668044());

        CartaEnergia_FernandaMolina_21668044 energiaRayo = new CartaEnergia_FernandaMolina_21668044("Base", 200, "Rayo");
        CartaEnergia_FernandaMolina_21668044 energiaFuego = new CartaEnergia_FernandaMolina_21668044("Base", 201, "Fuego");

        //armado mazo1
        List<Carta_FernandaMolina_21668044> cartasMazo1 = new ArrayList<>();

        // 4piikachu
        cartasMazo1.add(pikachu);
        cartasMazo1.add(pikachu);
        cartasMazo1.add(pikachu);
        cartasMazo1.add(pikachu);

        //4raichu
        cartasMazo1.add(raichu);
        cartasMazo1.add(raichu);
        cartasMazo1.add(raichu);
        cartasMazo1.add(raichu);

        // 4charmander
        cartasMazo1.add(charmander);
        cartasMazo1.add(charmander);
        cartasMazo1.add(charmander);
        cartasMazo1.add(charmander);

        // 4 charmeleon
        cartasMazo1.add(charmeleon);
        cartasMazo1.add(charmeleon);
        cartasMazo1.add(charmeleon);
        cartasMazo1.add(charmeleon);

        //4 pokeball

        cartasMazo1.add(pokeBall);
        cartasMazo1.add(pokeBall);
        cartasMazo1.add(pokeBall);
        cartasMazo1.add(pokeBall);

        // 4 pocion
        cartasMazo1.add(pocion);
        cartasMazo1.add(pocion);
        cartasMazo1.add(pocion);
        cartasMazo1.add(pocion);

        //4 profesorOak
        cartasMazo1.add(profesorOak);
        cartasMazo1.add(profesorOak);
        cartasMazo1.add(profesorOak);
        cartasMazo1.add(profesorOak);

        //4magneton
        cartasMazo1.add(magneton);
        cartasMazo1.add(magneton);
        cartasMazo1.add(magneton);
        cartasMazo1.add(magneton);

        //4charizard ex
        cartasMazo1.add(charizardEX);
        cartasMazo1.add(charizardEX);
        cartasMazo1.add(charizardEX);
        cartasMazo1.add(charizardEX);

        // 12energia rayo
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);
        cartasMazo1.add(energiaRayo);

        // 12 energia fuego
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);
        cartasMazo1.add(energiaFuego);

        Mazo_FernandaMolina_21668044 mazo1 = Mazo_FernandaMolina_21668044.crear(cartasMazo1);
        listados.agregarMazo(mazo1);

        //mazo 2 agua/psiquico
        List<Ataque_FernandaMolina_21668044> ataquesSquirtle = new ArrayList<>();ataquesSquirtle.add(pistolaAgua);
        CartaPokemon_FernandaMolina_21668044 squirtle = new CartaPokemon_FernandaMolina_21668044(
                "Base", 63, "Squirtle", null, 60, "Agua", "Rayo", null, 1, false, null, ataquesSquirtle);

        List<Ataque_FernandaMolina_21668044> ataquesWartortle = new ArrayList<>();ataquesWartortle.add(hidrobomba);
        CartaPokemon_FernandaMolina_21668044 wartortle = new CartaPokemon_FernandaMolina_21668044(
                "Base", 64, "Wartortle", "Squirtle", 90, "Agua", "Rayo", null, 2, false, null, ataquesWartortle);

        List<Ataque_FernandaMolina_21668044> ataquesAbra = new ArrayList<>();ataquesAbra.add(confusion);
        CartaPokemon_FernandaMolina_21668044 abra = new CartaPokemon_FernandaMolina_21668044(
                "Base", 96, "Abra", null, 50, "Psiquica", "Oscura", null, 1, false, null, ataquesAbra);

        List<Ataque_FernandaMolina_21668044> ataquesKadabra = new ArrayList<>();ataquesKadabra.add(psicorayo);
        CartaPokemon_FernandaMolina_21668044 kadabra = new CartaPokemon_FernandaMolina_21668044(
                "Base", 97, "Kadabra", "Abra", 80, "Psiquica", "Oscura", null, 2, false, null, ataquesKadabra);

        CartaEntrenador_FernandaMolina_21668044 superPocion = new CartaEntrenador_FernandaMolina_21668044(
                "Base", 102, "Super Pocion", "objeto", "Cura 60 a un pokemon", new EfectoCura_FernandaMolina_21668044(60));

        CartaEntrenador_FernandaMolina_21668044 cambio = new CartaEntrenador_FernandaMolina_21668044("Base", 103, "Cambio", "objeto", "Cambia tu pokemon activo por uno random de la banca", new EfectoCambio_FernandaMolina_21668044());

        CartaEnergia_FernandaMolina_21668044 energiaAgua = new CartaEnergia_FernandaMolina_21668044("Base", 202, "Agua");
        CartaEnergia_FernandaMolina_21668044 energiaPsiquica = new CartaEnergia_FernandaMolina_21668044("Base", 203, "Psiquica");


        List<Carta_FernandaMolina_21668044> cartasMazo2 = new ArrayList<>();
        // 4 squirtle
        cartasMazo2.add(squirtle);
        cartasMazo2.add(squirtle);
        cartasMazo2.add(squirtle);
        cartasMazo2.add(squirtle);

        // 4 wartortle
        cartasMazo2.add(wartortle);
        cartasMazo2.add(wartortle);
        cartasMazo2.add(wartortle);
        cartasMazo2.add(wartortle);

        // 4 abra
        cartasMazo2.add(abra);
        cartasMazo2.add(abra);
        cartasMazo2.add(abra);
        cartasMazo2.add(abra);

        // 4kadabra
        cartasMazo2.add(kadabra);
        cartasMazo2.add(kadabra);
        cartasMazo2.add(kadabra);
        cartasMazo2.add(kadabra);

        // 4Super Pocion
        cartasMazo2.add(superPocion);
        cartasMazo2.add(superPocion);
        cartasMazo2.add(superPocion);
        cartasMazo2.add(superPocion);

        // 4Cambio
        cartasMazo2.add(cambio);
        cartasMazo2.add(cambio);
        cartasMazo2.add(cambio);
        cartasMazo2.add(cambio);

        //4cambio
        cartasMazo2.add(profesorOak);
        cartasMazo2.add(profesorOak);
        cartasMazo2.add(profesorOak);
        cartasMazo2.add(profesorOak);

        //drowze
        cartasMazo2.add(drowzee);
        cartasMazo2.add(drowzee);
        cartasMazo2.add(drowzee);
        cartasMazo2.add(drowzee);

        //blastoise ex
        cartasMazo2.add(blastoiseEX);
        cartasMazo2.add(blastoiseEX);
        cartasMazo2.add(blastoiseEX);
        cartasMazo2.add(blastoiseEX);

        // 12 Energia Agua
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);
        cartasMazo2.add(energiaAgua);

        // 12 Energia Psiquica
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);
        cartasMazo2.add(energiaPsiquica);

        Mazo_FernandaMolina_21668044 mazo2 = Mazo_FernandaMolina_21668044.crear(cartasMazo2);
        listados.agregarMazo(mazo2);

        return Juego_FernandaMolina_21668044.iniciar(mazo1, mazo2);
}}