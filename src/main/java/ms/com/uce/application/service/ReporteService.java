package ms.com.uce.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ms.com.uce.application.service.interceptors.Auditar;
import ms.com.uce.application.service.interceptors.MedirTiempo;
import ms.com.uce.domain.model.Reporte;
import ms.com.uce.infrastructure.repository.ReporteRepositoryImpl;

@ApplicationScoped
@Transactional
public class ReporteService {
    @Inject
    private ReporteRepositoryImpl repoImpl;

    // @MedirTiempo
    public void guardarReporte(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("El hilo actual de ReporteService es: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        // try {
        //     Thread.sleep(2000);
        // } catch (Exception e) {
        //     System.out.println("Error al guardar el reporte: " + e.getMessage());
        // }
        this.repoImpl.persist(reporte);
    }
    @Auditar
    public void guardarListaReportes(List<Reporte> reportes) {
        for (Reporte rep : reportes) {
            this.guardarReporte(rep);
        }
    }
    @Auditar
    public void guardarListaReportesParalelo(List<Reporte> reportes) {
        reportes.parallelStream().forEach( rep -> {
            //Aquí se programa toda la logica aplicable a cada item de la lista
            this.guardarReporte(rep);
            });
    }
    

    public Reporte buscarPorId(Integer id) {
        return this.repoImpl.findById(id);
    }
}
