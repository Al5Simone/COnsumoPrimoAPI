import org.example.API;
import org.example.Database;
import org.example.Pokemon;

void main() {

    API api = new API();

    try {
        Pokemon p = api.getPokemonByName(IO.readln("Inserisci pokemon: "));
        IO.println(p);

        Database.getInstance().InserisciPokemon(p);
        IO.println("Salvato nel database!");
    } catch (Exception e) {
        System.err.println(e.getMessage());
    }
}