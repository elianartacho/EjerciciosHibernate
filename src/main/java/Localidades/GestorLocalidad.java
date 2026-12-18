package Localidades;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

public class GestorLocalidad {

    public void añadirLocalidad(Scanner sc,Session session){
       Transaction tx=null;
        try{
            tx=session.beginTransaction();
            System.out.print("Introduzca el id del localidad: ");
            String idlocalidad=sc.nextLine().trim();
            System.out.print("Introduzca el nombre del localidad: ");
            String nomlocalidad=sc.nextLine().trim();
            System.out.print("Introduzca el censo del localidad: ");
            int censolocalidad=Integer.parseInt(sc.nextLine().trim());
            System.out.print("Introduzca el numero de habitantes de la localidad: ");
            int numerohabitantesdelocalidad=Integer.parseInt(sc.nextLine().trim());
            System.out.println("Introduzca el nombre de la provincia: ");
            String nombreProvincia=sc.nextLine().trim();
            Localidad localidad=new Localidad(idlocalidad,nomlocalidad,censolocalidad,numerohabitantesdelocalidad,nombreProvincia);
            session.persist(localidad);
            tx.commit();
        }catch(Exception e){
            tx.rollback();
            System.out.println("Cambios no persistidos"+e.getMessage());
        }
    }

    public void consultarLocalidad(Scanner sc,Session session){
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            System.out.print("Introduzca el id de la localidad: ");
            String idlocalidad = sc.nextLine().trim();

            Localidad localidad = session.get(Localidad.class, idlocalidad);
            if (localidad != null) {
                System.out.println(localidad);
            } else {
                System.out.println("No existe ninguna localidad con el id: " + idlocalidad);
            }
            tx.commit();
        } catch (Exception e) {
                tx.rollback();
            System.out.println("Error al consultar la localidad: " + e.getMessage());
        }
    }

    public void actuallizarCenso(Scanner sc,Session session){
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            System.out.print("Introduzca el id de la localidad: ");
            String idlocalidad = sc.nextLine().trim();

            Localidad localidad = session.get(Localidad.class, idlocalidad);
            if (localidad != null) {
                System.out.print("Introduzca el nuevo censo de la localidad: ");
                int nuevoCenso = Integer.parseInt(sc.nextLine().trim());
                localidad.setCenso(nuevoCenso);
                session.merge(localidad);
                tx.commit();
                System.out.println("Censo actualizado correctamente.");
            } else {
                System.out.println("No existe ninguna localidad con el id: " + idlocalidad);
                tx.rollback();
            }
        } catch (Exception e) {
                tx.rollback();
            System.out.println("Censo no actualizado: " + e.getMessage());
        }
    }

    public void eliminarLocalidad(Scanner sc,Session session){
        Transaction tx=null;
        try{
            tx=session.beginTransaction();
            System.out.print("Introduzca el id de la localidad: ");
            String idlocalidad = sc.nextLine().trim();
            Localidad localidad = session.get(Localidad.class, idlocalidad);
            if (localidad != null) {
                session.remove(localidad);
                tx.commit();
                System.out.println("Localidades.Localidad eliminado correctamente.");
            }

        }catch(Exception e){
            tx.rollback();
            System.out.println("Error al eliminar la localidad: "+e.getMessage());
        }
    }
    public void mostrarLocalidades(Scanner sc,Session session){
        List<Localidad> localidades=session.createQuery("from Localidad").getResultList();
        for(Localidad localidad:localidades){
            System.out.println(localidad);
        }

    }
}
