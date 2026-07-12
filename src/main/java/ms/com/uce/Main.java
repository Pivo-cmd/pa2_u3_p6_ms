package ms.com.uce;

import java.util.ArrayList;
import java.util.List;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ms.com.uce.application.service.LibroService;
import ms.com.uce.domain.model.Libro;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

     public static class App implements QuarkusApplication {
        @Inject
        LibroService libroService;

        @Override
        public int run(String... args) {
            System.out.println("Conectandose a base de datos...");
            
            List<Libro> libros = new ArrayList<>();
             for (int i = 1; i <= 500000; i++) {
                Libro libro = new Libro();
                libro.setTitulo("Libro " + i);
                libro.setAutor("Autor " + i);
                libro.setIsbn("ISBN A" + i + "0CD");
                libro.setAnioPublicacion(2020);
                libros.add(libro);
            }
            
            // libroService.guardarListaLibros(libros);
            libroService.guardarListaLibrosParalelo(libros);
            
            return 0;
        }
    }
}