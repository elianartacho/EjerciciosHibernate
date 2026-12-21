package Empleado;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;

public class GestorEmpleado {

    public void crearRetenciones(Session sesion) {
        Transaction tx = null;
        try {
            tx = sesion.beginTransaction();
            ArrayList<Empleado> empleados = (ArrayList<Empleado>)sesion.createQuery("from Empleado", Empleado.class).getResultList();
            ArrayList<Departamento>departamentos=(ArrayList<Departamento>)sesion.createQuery("from Departamento", Departamento.class).getResultList();
            for (Empleado empleado : empleados) {
                for(Departamento departamento : departamentos) {
                    String nombreEmpleado=empleado.getNombre();
                    String nombreDepartamento=departamento.getNombre();
                    int salario=empleado.getSalario();

                }

            }

        }catch (Exception e) {
            tx.rollback();
            System.out.println("Cambios no persisitidos" + e.getMessage());
        }
    }
}
