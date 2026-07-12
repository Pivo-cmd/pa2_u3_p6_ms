package ms.com.uce.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ms.com.uce.application.service.interceptors.Auditar;
import ms.com.uce.domain.model.Libro;
import ms.com.uce.infrastructure.repository.LibroRepoImpl;

@ApplicationScoped
@Transactional
public class LibroService {
    @Inject
    private LibroRepoImpl repo;

    public void guardaLibro(Libro libro) {
        // try {
        //      Thread.sleep(200);
        //  } catch (Exception e) {
        //      System.out.println("Error al guardar el reporte: " + e.getMessage());
        //  }
        this.repo.persist(libro);
    }

    @Auditar
    public void guardarListaLibros(List<Libro> listaLibros){
        for (Libro l1 : listaLibros) {
            this.guardaLibro(l1);
        }
    }
    
    @Auditar
    public void guardarListaLibrosParalelo(List<Libro> listaLibros){
        listaLibros.parallelStream().forEach(libros -> {
            this.guardaLibro(libros);
        });
    }
}
