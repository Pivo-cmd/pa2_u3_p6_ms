package ms.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ms.com.uce.application.service.interceptors.MedirTiempo;
import ms.com.uce.domain.model.Factura;
import ms.com.uce.domain.model.Mail;
import ms.com.uce.domain.model.Reporte;
import ms.com.uce.infrastructure.repository.FacturaRepositoryImpl;

@Transactional
@ApplicationScoped
public class FacturaServiceCompletableFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepository;
    @Inject
    private ReporteService reporteServiceInyectado;
    @Inject
    private MailService mailServiceInyectado;
    @MedirTiempo
    public void guardarFactura(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("El hilo actual de FacturaService es: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId() + "\n");

        this.facturaRepository.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte reporte = new Reporte();
        reporte.setTitulo("Factura2");
        reporte.setDescripcion("Reporte de Factura2");
        reporte.setFecha(LocalDate.now());
        reporte.setTipo("Financiero");
        // Se especifica qué tarea se ejecutará de manera asíncrona y paralela
        CompletableFuture<Void> completableRepo =
                CompletableFuture.runAsync(
                    () -> this.reporteServiceInyectado.guardarReporte(reporte)
                    , executorService);

        Mail mail = new Mail();
        mail.setDestinatario("matias@test.com1");
        mail.setAsunto("Factura2");
        mail.setCuerpo("2La factura de hoy sera a las 3:00 pm");
        mail.setFechaEnvio(LocalDate.of(2015, 5, 1));
        CompletableFuture<Void> completableMail =
                CompletableFuture.runAsync(
                    () -> this.mailServiceInyectado.guardarMail(mail)
                    , executorService);

        //Espera hasta que las tareas asíncronas y paralelas finalicen
        CompletableFuture.allOf(completableRepo, completableMail).join();
        
    }
}
