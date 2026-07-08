package ms.com.uce.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ms.com.uce.application.service.interceptors.MedirTiempo;
import ms.com.uce.application.service.interceptors.MedirTiempo2;
import ms.com.uce.application.service.interceptors.MedirTiempo3;
import ms.com.uce.domain.model.Estudiante;
import ms.com.uce.domain.repository.EstudianteRepo;

@ApplicationScoped
@Transactional
public class EstudianteService {
    @Inject
    private EstudianteRepo repo;

    @MedirTiempo
    public void agregar(Estudiante e){
        this.repo.agregar(e);
    }
    @MedirTiempo2
    public void eliminar(Integer id){
        this.repo.eliminar(id);
    }
    @MedirTiempo3
    public void actualizar(Estudiante e){
        this.repo.actualizar(e);
    }
}
