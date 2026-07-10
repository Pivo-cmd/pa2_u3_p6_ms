package ms.com.uce.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "libro_r")
public class Libro extends PanacheEntityBase {
    @Id
    @SequenceGenerator(name = "seq_libro_r_generador", sequenceName = "seq_libro_r", allocationSize = 1)
    @GeneratedValue(generator = "seq_libro_r_generador", strategy = GenerationType.SEQUENCE)
    @Column(name = "lib_id")
    private Integer id;
    @Column(name = "lib_titulo")
    private String titulo;
    @Column(name = "lib_autor")
    private String autor;
    @Column(name = "lib_ISBN")
    private String isbn;
    @Column(name = "lib_anio_publicacion")
    private Integer anioPublicacion;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }
    public void setAnioPublicacion(Integer anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }
    @Override
    public String toString() {
        return "Libro [id=" + id + ", titulo=" + titulo + ", autor=" + autor + ", isbn=" + isbn + ", anioPublicacion="
                + anioPublicacion + "]";
    }
}
