package Empleado;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "retenciones")
public class Retenciones {
    @Id
    private int id;

    @Column(name = "Nombre_Empleado")
    private String nombreEmpleado;

    @Column(name = "Nombre_Departamento")
    private String nombreDepartamento;

    @Column(name = "Salario_Bruto")
    private double salarioBruto;

    @Column(name = "Retencion")
    private double retencion;

    @Column(name = "Salario_Neto")
    private double salarioNeto;

    public Retenciones() {
    }

    public Retenciones(String nombreEmpleado, String nombreDepartamento, double salarioBruto, double retencion, double salarioNeto) {
        this.nombreEmpleado = nombreEmpleado;
        this.nombreDepartamento = nombreDepartamento;
        this.salarioBruto = salarioBruto;
        this.retencion = retencion;
        this.salarioNeto = salarioNeto;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public String getNombreDepartamento() {
        return nombreDepartamento;
    }

    public void setNombreDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
    }

    public double getSalarioBruto() {
        return salarioBruto;
    }

    public void setSalarioBruto(double salarioBruto) {
        this.salarioBruto = salarioBruto;
    }

    public double getRetencion() {
        return retencion;
    }

    public void setRetencion(double retencion) {
        this.retencion = retencion;
    }

    public double getSalarioNeto() {
        return salarioNeto;
    }

    public void setSalarioNeto(double salarioNeto) {
        this.salarioNeto = salarioNeto;
    }
}
