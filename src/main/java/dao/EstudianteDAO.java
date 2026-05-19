package dao;

import configuracion.JPAUtil;
import jakarta.persistence.EntityManager;
import modelos.Estudiante;

import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO{
    /*
    Create
    Read
    Update
    Delete
     */

    /**
     * Guarda un estudiante en la base de datos
     *
     * @param estudiante
     */
    public void guardar(Estudiante estudiante) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(estudiante);
            em.getTransaction().commit();
            System.out.println("Estudiante guardado con exito");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    /**
     * Lista todos los estudiantes de la base de datos
     *
     * @return
     */
    public List<Estudiante> listar() {
        List<Estudiante> estudiantes = new ArrayList<>();
        EntityManager em = JPAUtil.getEntityManager();
        try {
            estudiantes = em.createQuery("SELECT e FROM Estudiante e", Estudiante.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return estudiantes;
    }

    /**
     * Busca un estudiante por su id
     *
     * @param id
     * @return
     */
    public Estudiante buscar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Estudiante.class, (long) id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return null;
    }

    /**
     * Elimina un estudiante por su id
     *
     * @param id
     */
    public void eliminar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Estudiante temporal = em.find(Estudiante.class, (long) id);

            if (temporal != null) {
                em.remove(temporal);
                System.out.println("Estudiante eliminado con exito");
            } else {
                System.out.println("No existe un estudiante con ese ID");
            }

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            System.out.println("Error al eliminar el estudiante: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    /**
     * Edita un estudiante existente
     *
     * @param estudiante
     */
    public void editar(Estudiante estudiante) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.merge(estudiante);
            em.getTransaction().commit();
            System.out.println("Estudiante editado con exito");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}