package ms.com.uce.domain.repository;

import ms.com.uce.domain.model.Auditoria;

public interface  AuditoriaRepo {
    public void agregar(Auditoria auditoria);
    public void eliminar(Integer id);
    public void actualizar(Auditoria auditoria);
}
