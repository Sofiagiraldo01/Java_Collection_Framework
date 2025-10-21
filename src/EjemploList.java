import java.util.ArrayList; // Importamos la clase ArrayList del paquete java.util



public class EjemploList {
    public static void main(String[] args) {

        // Creamos una lista de tipo String llamada "juegos"//
        ArrayList<String> juegos = new ArrayList<>();

        // Agregamos elementos a la lista//
        juegos.add("Minecraft");
        juegos.add("FIFA 25");
        juegos.add("GTA V");

        // Mostramos todo el contenido de la lista//
        System.out.println("Lista de juegos: " + juegos);

        // Accedemos al primer elemento de la lista usando su índice//
        System.out.println("Primer juego: " + juegos.get(0));
    }
}


