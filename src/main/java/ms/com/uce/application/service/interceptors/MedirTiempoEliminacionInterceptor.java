package ms.com.uce.application.service.interceptors;

import java.time.LocalDate;
import java.util.Arrays;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import ms.com.uce.domain.model.Auditoria;
import ms.com.uce.domain.repository.AuditoriaRepo;

@MedirTiempo2
@Interceptor
public class MedirTiempoEliminacionInterceptor {
    @Inject
    private AuditoriaRepo repo;
    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();

        try {
            return context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            long tiempoMs = fin - inicio;

            String nombreMetodo = context.getMethod().getName();
            String argumentos = Arrays.toString(context.getParameters());

            Auditoria auditoria = new Auditoria();
            auditoria.setMetodo(nombreMetodo);
            auditoria.setArgumento(argumentos);
            auditoria.setFechaEjecucion(LocalDate.now());
            auditoria.setTiempoEjecucion(tiempoMs);
            repo.agregar(auditoria);
        }
    }
}
