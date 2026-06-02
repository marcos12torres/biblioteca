package biblioteca.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import biblioteca.dominio.Bibliotecario;
import biblioteca.dominio.Persona;
import biblioteca.dominio.Usuario;
import biblioteca.util.CompararPorApellido;

public class JavaCollectionFrameworkTest {

    public static void main(String[] args) {

        Usuario ana = new Usuario("Ana", "Ruiz", 3, 24, 235456);
        Usuario luis = new Usuario("Luis", "Perez", 4, 25, 38475656);

        Bibliotecario bibliotecario = new Bibliotecario("Juan", "Gonzalez", 45, 273646);

        List<Persona> listPersonas = new ArrayList<>();

        listPersonas.add(ana);
        listPersonas.add(bibliotecario);
        listPersonas.add(luis);

        for (int i = 0; i < listPersonas.size(); i++) {
            System.out.println(listPersonas.get(i));
        }

        Set<Persona> hashPersonas = new HashSet<>();

        hashPersonas.add(ana);
        hashPersonas.add(bibliotecario);
        hashPersonas.add(luis);
        hashPersonas.add(luis);

        for (Persona p : hashPersonas) {
            System.out.println(p);
        }

        HashMap<Integer, Usuario> usuarios = new HashMap<>();

        usuarios.put(1, ana);

        System.out.println(usuarios.get(1));

        Iterator<Persona> it = listPersonas.iterator();

        while (it.hasNext()) {

            Persona p = it.next();

            if (p.equals(ana)) {
                // it.remove();
            }
        }

        List<String> nombres = new ArrayList<>();

        nombres.add("Juan");
        nombres.add("Ana");
        nombres.add("Luis");

        Collections.sort(nombres);

        Collections.reverse(nombres);

        System.out.println(nombres);

        List<Integer> numeros = new ArrayList<>(Arrays.asList(5, 3, 7, 5, 1));

        Collections.sort(numeros);

        System.out.println(numeros);

        Collections.sort(listPersonas);

        Collections.sort(listPersonas, new CompararPorApellido());

        Collections.sort(listPersonas, (p1, p2) -> Integer.compare(p1.getEdad(), p2.getEdad()));

        System.out.println(listPersonas);

    }
}
