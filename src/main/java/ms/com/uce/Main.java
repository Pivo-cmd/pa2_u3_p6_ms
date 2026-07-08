package ms.com.uce;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ms.com.uce.application.service.EstudianteService;
import ms.com.uce.domain.model.Estudiante;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

     public static class App implements QuarkusApplication {
        @Inject
        EstudianteService estudianteService;   // Inyectamos el servicio

        @Override
        public int run(String... args) {
            System.out.println("Conectandose a base de datos...");

            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Juan");
            estudiante.setApellido("Perez");
            estudiante.setEmail("juan.perez@example.com");

            estudianteService.agregar(estudiante);

            System.out.println("Estudiante creado y auditoría registrada.");
            return 0;
        }
    }
}