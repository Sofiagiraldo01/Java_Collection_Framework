import java.util.HashMap;  // Importamos HashMap
import java.util.TreeMap;  // Importamos TreeMap


public class EjemploMap {
    public static void main(String[] args) {

        // Creamos un HashMap que asocia un String (clave) con un Integer (valor)
        HashMap<String, Integer> puntuaciones = new HashMap<>();

        // Agregamos pares clave-valor
        puntuaciones.put("Minecraft", 95);
        puntuaciones.put("FIFA 25", 89);
        puntuaciones.put("GTA V", 97);

        // Mostramos el contenido completo del HashMap
        System.out.println("Puntuaciones (HashMap): " + puntuaciones);

        // Obtenemos un valor a partir de su clave
        System.out.println("Puntuación de FIFA 25: " + puntuaciones.get("FIFA 25"));

        // Creamos un TreeMap a partir del HashMap para ver los elementos ordenados por clave
        TreeMap<String, Integer> puntuacionesOrdenadas = new TreeMap<>(puntuaciones);

        // Mostramos el TreeMap (ahora ordenado alfabéticamente por las claves)
        System.out.println("Puntuaciones ordenadas (TreeMap): " + puntuacionesOrdenadas);
    }
}


