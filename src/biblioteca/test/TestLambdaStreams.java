package biblioteca.test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import biblioteca.dominio.Bibliotecario;
import biblioteca.dominio.Persona;
import biblioteca.dominio.Usuario;

public class TestLambdaStreams {

    public static void main(String[] args) {

        // ============================
        // OBJETOS DEL DOMINIO
        // ============================

        Usuario ana = new Usuario("Ana", "Ruiz", 3, 17, 4564537);

        Usuario luis = new Usuario("Luis", "Perez", 4, 25, 45645371);

        Bibliotecario bibliotecario = new Bibliotecario(
                "Juan",
                "Gonzalez",
                45,
                46574738);

        Usuario p1 = new Usuario(
                "Julio",
                "Quintana",
                3,
                34,
                234344);

        // ============================
        // SET
        // ============================

        Set<Persona> personas = new HashSet<>();

        personas.add(bibliotecario);
        personas.add(ana);
        personas.add(luis);
        personas.add(p1);

        // ============================
        // LIST
        // ============================

        List<Persona> listPersonas = new ArrayList<>();

        listPersonas.add(ana);
        listPersonas.add(bibliotecario);
        listPersonas.add(luis);

        // ============================
        // PREDICATE
        // ============================

        Predicate<Persona> mayorEdad = p -> p.getEdad() >= 18;

        System.out.println(mayorEdad.test(ana));

        // ============================
        // CONSUMER
        // ============================

        Consumer<Persona> mostrar = p -> System.out.println(p);

        mostrar.accept(bibliotecario);

        // ============================
        // FUNCTION
        // ============================

        Function<Persona, String> obtenerNombre = p -> p.getNombre();

        System.out.println(obtenerNombre.apply(luis));

        // ============================
        // SUPPLIER
        // ============================

        Supplier<Usuario> crearUsuario = () -> new Usuario(
                "Nuevo",
                "Usuario",
                3,
                20,
                324856);

        Usuario u = crearUsuario.get();

        mostrar.accept(u);

        // ============================
        // STREAM API
        // ============================

        personas.stream()
                .filter(p -> p.getEdad() > 18)
                .map(p -> p.getNombre())
                .forEach(System.out::println);

        listPersonas.stream()
                .sorted((p, p2) -> Integer.compare(p.getEdad(), p2.getEdad()))
                .forEach(System.out::println);

        long cantidad = personas.stream()
                .filter(p -> p.getEdad() >= 18)
                .count();

        System.out.println("Personas mayores a 18 años: " + cantidad);

        List<String> nombres = personas.stream()
                .map(p -> p.getNombre())
                .collect(Collectors.toList());

        System.out.println(nombres);
    }

}
