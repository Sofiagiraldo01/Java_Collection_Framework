import java.util.LinkedList; // Importamos la clase LinkedList
import java.util.Queue;      // Importamos la interfaz Queue

public class EjemploQueue {
    public static void main(String[] args) {

        // Creamos una cola (Queue) de tipo String
        Queue<String> jugadores = new LinkedList<>();

        // Agregamos elementos a la cola (se encolan al final)
        jugadores.add("Miguel");
        jugadores.add("Sara");
        jugadores.add("Juan");

        // Mostramos el contenido actual de la cola
        System.out.println("Cola de jugadores: " + jugadores);

        // poll() elimina y devuelve el primer elemento de la cola
        System.out.println("Turno de: " + jugadores.poll());

        // peek() muestra el primer elemento sin eliminarlo
        System.out.println("Siguiente en la cola: " + jugadores.peek());

        // Mostramos la cola actual después de atender a uno
        System.out.println("Cola actual: " + jugadores);
    }
}


