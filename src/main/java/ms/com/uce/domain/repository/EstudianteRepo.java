package ms.com.uce.domain.repository;

import ms.com.uce.domain.model.Estudiante;

public interface EstudianteRepo {
    
    public void agregar(Estudiante estudiante);
    public void eliminar(Integer id);
    public void actualizar(Estudiante estudiante);
}
