package ms.com.uce.application.service.interceptors;

import java.io.FileWriter;
import java.time.LocalDateTime;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Archivo
@Interceptor
public class ArchivoInterceptor {
    @AroundInvoke
    public Object interceptar(InvocationContext context) throws Exception {
        try {
            FileWriter escritor = new FileWriter("archivo_estudiante.txt");
            escritor.write("Nombre método interceptado: "+ context.getMethod().getName() + "\n");
            escritor.write("Hora: " + LocalDateTime.now() + "\n");
            escritor.close();
            System.out.println("Archivo creado y escrito correctamente");
        } catch (Exception e) {
            System.out.println("Error al escribir el archivo");
            e.printStackTrace();
        }
        return context.proceed();
        
    }
}
