package Localidades;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.Scanner;

public class Main {
    private  static Scanner sc = new Scanner(System.in);
    private static GestorLocalidad gestor=new GestorLocalidad();
    private static SessionFactory factory=null;
    private static Session session=null;
    public static void main(String[] args) {
        try {
            factory = HibernateUtil.getSessionFactory();
            session = factory.openSession();


            boolean salir = false;
            while (!salir) {
                System.out.println("Elige una opcion: \n" +
                        "1.Añadir una localidad\n" +
                        "2.Consultar una localidad\n" +
                        "3.Actualizar el censo\n" +
                        "4.Eliminar una localidad\n" +
                        "5.Mostrar todas las localidades\n" +
                        "6.Salir");
                int opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        gestor.añadirLocalidad(sc, session);
                        break;
                    case 2:
                        gestor.consultarLocalidad(sc, session);
                        break;
                    case 3:
                        gestor.actuallizarCenso(sc,session);
                        break;
                    case 4:
                        gestor.eliminarLocalidad(sc,session);
                        break;
                    case 5:
                        gestor.mostrarLocalidades(sc,session);
                        break;
                    case 6:
                        salir = true;
                        break;
                }
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally {
            session.close();
            factory.close();
            sc.close();
        }

    }

}
