package ms.com.uce.application.service;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import ms.com.uce.domain.model.Reporte;
@Dependent
public class ReporteServiceTarea implements Runnable {

    @Inject
    private ReporteService reporteService;

    private Reporte reporte;

    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }

    @Override
    public void run() {
        this.reporteService.guardarReporte(this.reporte);
    }
}
