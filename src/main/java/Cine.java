import java.util.ArrayList;
import java.util.List;

public class Cine {
    private List<Pelicula> peliculas;

    public Cine() {
        this.peliculas = new ArrayList<>();
    }

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }


    public void agregarPelicula(Pelicula pelicula) {
        if (pelicula != null) {
            peliculas.add(pelicula);
        }
    }
}