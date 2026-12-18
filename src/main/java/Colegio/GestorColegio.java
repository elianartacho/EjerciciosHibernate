package Colegio;

import Localidades.Localidad;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.Scanner;

public class GestorColegio {

    public void actualizarSegunTipo(Scanner sc, Session sesion) {
        Transaction tx = null;
        try {
            tx = sesion.beginTransaction();
            System.out.println("Introduce la matricula");
            int matriculaIntroducida = Integer.parseInt(sc.nextLine().trim());
            ArrayList<Alumno> alumnos = (ArrayList<Alumno>) sesion.createQuery("from Alumno", Alumno.class).getResultList();

            Alumno alumnoEncontrado = null;
            for (Alumno alumno : alumnos) {
                if (alumno.getId() == matriculaIntroducida) {
                    alumnoEncontrado = alumno;
                    break;
                }
            }


            if (alumnoEncontrado == null) {
                System.out.println("No existe ningun alumno con la matricula: " + matriculaIntroducida);
                System.out.print("Desea darlo de alta? (S/N): ");
                String respuesta = sc.nextLine().trim();

                if (respuesta.equalsIgnoreCase("S")) {
                    System.out.println("Introduce el nombre del alumno");
                    String nombre = sc.nextLine();
                    System.out.println("Introduce el apellido del alumno");
                    String apellido = sc.nextLine();
                    System.out.println("Introduce la nota del alumno");
                    int nota = Integer.parseInt(sc.nextLine());
                    Alumno alumnoNuevo = new Alumno(matriculaIntroducida,nombre, apellido, nota);
                    sesion.persist(alumnoNuevo);

                }
            } else {
                ArrayList<Cambio> cambios = (ArrayList<Cambio>) sesion.createQuery("from Cambio", Cambio.class).getResultList();

                for (Cambio cambio : cambios) {
                    if (cambio.getMatricula() == matriculaIntroducida){
                        String tipo= cambio.getTipo();

                        if ("BJ".equalsIgnoreCase(tipo)) {
                            sesion.remove(alumnoEncontrado);
                            System.out.println("Baja realizada con exito");
                        } else if ("MD".equalsIgnoreCase(tipo)) {
                            int notaNueva = alumnoEncontrado.getNota() + cambio.getIncremento();
                            alumnoEncontrado.setNota(notaNueva);
                            sesion.merge(alumnoEncontrado);
                            System.out.println("Nota actualizada con exito");
                        }
                    }
                }
            }
            tx.commit();

        ArrayList<Alumno> alumnosActualizado = (ArrayList<Alumno>) sesion.createQuery("from Alumno", Alumno.class).getResultList();
            for (Alumno alumno : alumnosActualizado) {
                System.out.println(alumno);
            }

        } catch (Exception e) {
            tx.rollback();
            System.out.println("Cambios no persisitidos" + e.getMessage());
        }
    }



}