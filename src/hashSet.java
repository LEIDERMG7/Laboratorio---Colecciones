import java.util.HashSet;
import java.util.Set;

public class hashSet {

    Set<String> libros = new HashSet<>();

    public void agregarLibro(String libro){
        libros.add(libro);
    }

    public void mostrarLibros(){
        System.out.println("Libros disponibles: ");
        for(String libro : libros){
            System.out.println(libro);
        }
    }

    public void buscarLibro(String libro) {
        if (libros.contains(libro)) {
            System.out.println("El libro está disponible.");
        } else {
            System.out.println("No se encontró el libro.");
        }
    }

    public void contarLibros() {
        System.out.println("Total libros únicos: " + libros.size());
    }
}
