package ms.com.uce.infrastructure.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ms.com.uce.domain.model.Estudiante;
import ms.com.uce.domain.repository.EstudianteRepo;
@ApplicationScoped
@Transactional
public class EstudianteRepoImpl implements EstudianteRepo{

    @Inject
    private EntityManager em;

    @Override   
    public void actualizar(Estudiante estudiante) {
        this.em.merge(estudiante);
    }

    @Override
    public void agregar(Estudiante estudiante) {
        this.em.persist(estudiante);        
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.em.find(Estudiante.class, id));
    }

}
