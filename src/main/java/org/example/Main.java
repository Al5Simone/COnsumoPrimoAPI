import org.example.API;

void main() {
    API api = new API();

    try {
        IO.println(api.getPokemonByName(IO.readln("Inserisci pokemon: ")));

    } catch (Exception e) {
        System.err.println(e.getMessage());
    }
}