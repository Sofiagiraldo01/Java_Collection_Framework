import java.util.HashSet; // Importamos la clase HashSet

public class EjemploSet {
    public static void main(String[] args) {

        // Creamos un conjunto de tipo String llamado "consolas"
        HashSet<String> consolas = new HashSet<>();

        // Agregamos elementos (no se permiten duplicados)
        consolas.add("PlayStation");
        consolas.add("Xbox");
        consolas.add("Nintendo Switch");
        consolas.add("PlayStation"); // Este duplicado será ignorado automáticamente

        // Imprimimos el conjunto de consolas
        System.out.println("Consolas disponibles: " + consolas);
    }
}


