import java.util.ArrayList;

public class arrayList {

    ArrayList<String> tareas = new ArrayList<>();

    public void agregarTarea(String tarea){
        tareas.add(tarea);
    }

    public void mostrarTareas() {
        System.out.println("Tareas pendientes:");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println((i + 1) + ". " + tareas.get(i));
        }
    }

    public void eliminarTarea(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            tareas.remove(indice);
            System.out.println("Tarea eliminada.");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public void contarTareas() {
        System.out.println("Total tareas: " + tareas.size());
    }
}