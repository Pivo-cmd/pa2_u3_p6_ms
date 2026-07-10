package ms.com.uce.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditoria_correcion")
public class Auditoria {
    @Id
    @SequenceGenerator(name = "seq_auditoria_generador", sequenceName = "seq_audirotia", allocationSize = 1)
    @GeneratedValue(generator = "seq_auditoria_generador", strategy = GenerationType.SEQUENCE)
    @Column(name = "audi_id")
    private Integer id;
    @Column(name = "audi_metodo")
    private String metodo;
    @Column(name = "audi_argumentos")
    private String argumento;
    @Column(name = "audi_fecha_ejecucion")
    private LocalDateTime fechaEjecucion;
    @Column(name = "audi_tiempo_ejecucion")
    private Long tiempoEjecucion;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getMetodo() {
        return metodo;
    }
    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }
    public String getArgumento() {
        return argumento;
    }
    public void setArgumento(String argumento) {
        this.argumento = argumento;
    }
    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }
    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }
    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }
    public void setTiempoEjecucion(Long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }
    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", metodo=" + metodo + ", argumento=" + argumento + ", fechaEjecucion="
                + fechaEjecucion + ", tiempoEjecucion=" + tiempoEjecucion + "]";
    }    

}
