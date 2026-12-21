package Empleado;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class GestorEmpleado {

    public void crearRetenciones(Session sesion) {
        Transaction tx = null;
        try {
            tx = sesion.beginTransaction();
            List<Empleado> empleados = sesion.createQuery("from Empleado", Empleado.class).getResultList();

            for (Empleado empleado : empleados) {
                String nombreEmpleado = empleado.getNombre();

                String nombreDepartamento = "Sin departamento";
                if (empleado.getDepartamento() != null) {
                    nombreDepartamento = empleado.getDepartamento().getNombre();
                }

                int salarioBruto = empleado.getSalario();
                double porcentaje = 0.20;
                if (salarioBruto < 1500) {
                    porcentaje = 0.10;
                } else if (salarioBruto < 2500) {
                    porcentaje = 0.15;
                }

                double retencion = salarioBruto * porcentaje;
                double salarioNeto = salarioBruto - retencion;

                Retenciones fila = new Retenciones();
                fila.setNombreEmpleado(nombreEmpleado);
                fila.setNombreDepartamento(nombreDepartamento);
                fila.setSalarioBruto(salarioBruto);
                fila.setRetencion(retencion);
                fila.setSalarioNeto(salarioNeto);

                sesion.persist(fila);
            }

            tx.commit();
            System.out.println("Retenciones guardadas correctamente.");
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Cambios no persistidos: " + e.getMessage());
        }

    }

    public  void actualizarRetenciones(Session sesion) {
        Transaction tx = null;
        try {
            tx = sesion.beginTransaction();
            List<Retenciones> filas = sesion.createQuery("from Retenciones", Retenciones.class).getResultList();
            for (Retenciones retencion : filas) {
                Double salarioNeto = retencion.getSalarioNeto();
                if (salarioNeto < 750) {
                    retencion.setSalarioNeto(1000);
                } else if (salarioNeto >= 750 && salarioNeto < 2200) {
                    retencion.setSalarioNeto(2300);
                } else if (salarioNeto >= 2200 && salarioNeto < 3200) {
                    retencion.setSalarioNeto(3300);
                }
            }
            tx.commit();
        }catch (Exception e) {
            tx.rollback();
            System.out.println("Cambios no persistidos: " + e.getMessage());
        }
    }

    public void mostrasretenciones(Session sesion) {
        Transaction tx = null;
        try {
            tx = sesion.beginTransaction();
            List<Retenciones> listaActualizada = sesion
                    .createQuery("FROM Retenciones", Retenciones.class)
                    .getResultList();

            for (Retenciones fila : listaActualizada) {
                System.out.println(fila.toString());
            }
        }catch (Exception e) {
            tx.rollback();
            System.out.println("Cambios no persistidos: " + e.getMessage());
        }
    }
}
