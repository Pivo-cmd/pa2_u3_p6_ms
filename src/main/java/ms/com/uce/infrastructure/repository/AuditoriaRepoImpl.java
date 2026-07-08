package ms.com.uce.infrastructure.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ms.com.uce.domain.model.Auditoria;
import ms.com.uce.domain.repository.AuditoriaRepo;
@ApplicationScoped
@Transactional
public class AuditoriaRepoImpl implements  AuditoriaRepo{

    @Inject
    private EntityManager em;

    @Override
    public void actualizar(Auditoria auditoria) {
        this.em.merge(auditoria);                
    }

    @Override
    public void agregar(Auditoria auditoria) {
        this.em.persist(auditoria);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.em.find(Auditoria.class, id));
    }

}
