package dao;

import configuracion.JPAUtil;
import jakarta.persistence.EntityManager;
import modelos.Ciudad;

import java.util.ArrayList;
import java.util.List;

public class CiudadDAO implements CRUD<Ciudad>{
    /*
    Create
    Read
    Update
    Delete
     */

    /**
     * Guarda una ciudad en la base de datos
     *
     * @param ciudad
     */
    public void guardar(Ciudad ciudad) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(ciudad);
            em.getTransaction().commit();
            System.out.println("Ciudad guardada con exito");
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
     * Lista todas las ciudades de la base de datos
     *
     * @return
     */
    public List<Ciudad> listar() {
        List<Ciudad> ciudades = new ArrayList<>();
        EntityManager em = JPAUtil.getEntityManager();
        try {
            ciudades = em.createQuery("SELECT c FROM Ciudad c", Ciudad.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return ciudades;
    }

    /**
     * Busca una ciudad por su id
     *
     * @param id
     * @return
     */
    public Ciudad buscar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Ciudad.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return null;
    }

    /**
     * Elimina una ciudad por su id
     *
     * @param id
     */
    public void eliminar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Ciudad temporal = em.find(Ciudad.class, id);

            if (temporal != null) {
                em.remove(temporal);
                System.out.println("Ciudad eliminada con exito");
            } else {
                System.out.println("No existe una ciudad con ese ID");
            }

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            System.out.println("Error al eliminar la ciudad: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    public void editar(Ciudad ciudad) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.merge(ciudad);
            em.getTransaction().commit();
            System.out.println("Ciudad editada con exito");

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