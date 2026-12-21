package Empleado;

import jakarta.persistence.*;

@Entity
@Table(name = "empleado")
public class Empleado {
    @Id
    @Column(name="emp_no")
    private String codigoEmpleado;
    private String nombre;
    private int salario;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dept_no")
    private Departamento departamento;

    public Empleado() {
    }

    public Empleado(String codigoEmpleado, String nombre, int salario, Departamento departamento) {
        this.codigoEmpleado = codigoEmpleado;
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = departamento;
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        String nombreDept = (departamento != null) ? departamento.getNombre() : "null";
        return "Empleado{" +
                "codigoEmpleado='" + codigoEmpleado + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salario=" + salario +
                ", departamento=" + nombreDept +
                '}';
    }
}

