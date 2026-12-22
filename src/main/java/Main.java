import java.util.List;

public class Main {
    public static void main(String[] args) {
        Cine cine = new Cine();
        cine.agregarPelicula(new Pelicula("El viaje de Chihiro", "Hayao Miyazaki", 2001));
        cine.agregarPelicula(new Pelicula("La princesa Mononoke", "Hayao Miyazaki", 1997));
        cine.agregarPelicula(new Pelicula("Parasitos", "Bong Joon-ho", 2019));

        List<Pelicula> deMiyazaki = cine.buscarPorDirector("Hayao Miyazaki");
        for (Pelicula p : deMiyazaki) {
            System.out.println(p);
        }

        System.out.println("Total encontradas: " + deMiyazaki.size());
    }
}