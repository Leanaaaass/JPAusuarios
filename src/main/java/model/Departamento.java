package model;
import jakarta. persistence.*;
@Entity
@Table(name="departamento")

@NamedQueries({
        @NamedQuery(name="Departamento.all",query="select d from Departamento d")
}
)

public class Departamento {
    @Id
    @SequenceGenerator(name = "seqDepartamento", sequenceName = "seq_departamento", allocationSize = 1, initialValue = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqDepartamento")
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100, unique = true)
    private String nombre;

    public Departamento() {}

    public Departamento(String nombre) {
        this.nombre = nombre;
    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    @Override
    public String toString() {
        return "Departamento{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
