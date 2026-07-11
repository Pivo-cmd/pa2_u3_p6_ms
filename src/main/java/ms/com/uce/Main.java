package ms.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ms.com.uce.application.service.ReporteService;
import ms.com.uce.domain.model.Reporte;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

     public static class App implements QuarkusApplication {
        @Inject
        ReporteService reporteService;

        @Override
        public int run(String... args) {
            System.out.println("Conectandose a base de datos...");
            List<Reporte> reportes = new ArrayList<>();
             for (int i = 1; i <= 100000; i++) {
            Reporte reporte = new Reporte();
            reporte.setTitulo("Reporte " + i);
            reporte.setDescripcion("Descripción del reporte " + i);
            reporte.setFecha(LocalDate.now());
            reporte.setTipo("Tipo " + "Agencia");          
            reportes.add(reporte);
            }
            // this.reporteService.guardarListaReportes(reportes);
            this.reporteService.guardarListaReportesParalelo(reportes);

            return 0;
        }
    }
}