public class main {
    public static void main(String[] args) {

        arrayList tareas = new arrayList();

        tareas.agregarTarea("Estudiar Java");
        tareas.agregarTarea("Hacer ejercicio");
        tareas.agregarTarea("Leer");
        tareas.mostrarTareas();
        tareas.eliminarTarea(0);
        tareas.mostrarTareas();
        tareas.contarTareas();
        System.out.println("------------------");

        hashSet biblioteca = new hashSet();
        biblioteca.agregarLibro("El Quijote");
        biblioteca.agregarLibro("Cien años de soledad");
        biblioteca.agregarLibro("El Quijote"); // duplicado
        biblioteca.mostrarLibros();
        biblioteca.buscarLibro("El Quijote");
        biblioteca.contarLibros();
        System.out.println("------------------");


    }
}
