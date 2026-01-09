import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Pedro", "Alberto", "Juan");

        // Creamos un Stream desde la lista
        Stream<String> flujo = nombres.stream();

        //Forma habitual
        nombres.stream()
                .map(String::toUpperCase)        // Transformar a mayúsculas
                .filter(n -> n.startsWith("A"))  // Quedarnos con los que empiezan con A
                .forEach(System.out::println);   // Mostrar cada elemento

        //Demostracion de evaluacion perezosa

        nombres.stream()
                .map(nombre -> {
                    System.out.println("Procesando: " + nombre);
                    return nombre.toUpperCase();
                });

        //Ejemplo con operacion terminal
        long cantidad = nombres.stream()
                .map(nombre -> {
                    System.out.println("Procesando: " + nombre);
                    return nombre.toUpperCase();
                })
                .count();

        System.out.println("Cantidad: " + cantidad);
    }
}
