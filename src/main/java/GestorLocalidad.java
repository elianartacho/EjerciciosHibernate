import org.hibernate.Session;
import org.hibernate.Transaction;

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

    public void consultarLocalidad(){

    }

    public void actuallizarCenso(){

    }

    public void eliminarLocalidad(){

    }
    public void mosatrarLocalidades(){

    }
}
