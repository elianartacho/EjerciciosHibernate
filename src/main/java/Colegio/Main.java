package Colegio;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.Scanner;


public class Main {
    private static Scanner sc= new Scanner(System.in);
    private static GestorColegio gc= new GestorColegio();
    private static SessionFactory factory=null;
    private static Session sesion=null;
    public static void main(String[] args) {
        try{
            factory=HibernateUtil.getSessionFactory();
            sesion=factory.openSession();

            System.out.println("--Inicio busqueda Alumno--");
            gc.actualizarSegunTipo(sc,sesion);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally {
            sesion.close();
            factory.close();
            sc.close();
        }

    }
}
