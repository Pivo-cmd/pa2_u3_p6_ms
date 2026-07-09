package ms.com.uce.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ms.com.uce.application.service.interceptors.Archivo;
import ms.com.uce.application.service.interceptors.Auditar;
import ms.com.uce.domain.model.Estudiante;
import ms.com.uce.domain.repository.EstudianteRepo;

@ApplicationScoped
@Transactional
public class EstudianteService {
    @Inject
    private EstudianteRepo repo;

    @Archivo
    public void agregar(Estudiante e){
        this.repo.agregar(e);
    }
    @Auditar
    public void eliminar(Integer id){
        this.repo.eliminar(id);
    }
    @Auditar
    public void actualizar(Estudiante e){
        this.repo.actualizar(e);
    }
}
