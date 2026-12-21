package Empleado;

import jakarta.persistence.*;
import org.hibernate.List;

import java.util.ArrayList;

@Entity
@Table(name = "departamento")
public class Departamento {
    @Id
    private int dep_no;
    private String nombre;
    private String ubicacion;
    @OneToMany(mappedBy = "departamento", fetch = FetchType.LAZY)
    private List<Empleado> empleados = new ArrayList<>();


    public Departamento(int dep_no, String nombre, String ubicacion) {
        this.dep_no = dep_no;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }
    public Departamento() {}

    public int getDep_no() {
        return dep_no;
    }

    public void setDep_no(int dep_no) {
        this.dep_no = dep_no;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "Departamento{" +
                "dep_no=" + dep_no +
                ", nombre='" + nombre + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                '}';
    }
}
