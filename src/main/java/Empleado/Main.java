package Empleado;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class Main {
    private static GestorEmpleado ge=new GestorEmpleado();
    private static SessionFactory factory=null;
    private static Session session=null;

    public static void main(String[] args) {
        try{
            factory=HibernateUtil.getSessionFactory();
            session=factory.openSession();
          //  ge.crearRetenciones(session);
          //  ge.actualizarRetenciones(session);
            ge.mostrasretenciones(session);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally{
            session.close();
            factory.close();
        }
    }

}
