package modelo.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import modelo.entidades.Alimento;

public class AlimentoDAO {

    private static final EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("persistencia");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    /* ===================== CRUD ===================== */

    // LISTAR
    public List<Alimento> getAlimentos() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Alimento> q =
                em.createQuery("SELECT a FROM Alimento a", Alimento.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // BUSCAR POR ID
    public Alimento getAlimentoById(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Alimento.class, id);
        } finally {
            em.close();
        }
    }

    // INSERTAR
    public void insert(Alimento alimento) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(alimento);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Alimento a = em.find(Alimento.class, id);
            if (a == null) return false;
            em.remove(a);
            em.getTransaction().commit();
            return true;
        } finally {
            em.close();
        }
    }

    // ACTUALIZAR (EDITAR)
    public boolean update(int id, String nombre, String categoria, int cantidad, java.sql.Date fechaCaducidad) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Alimento a = em.find(Alimento.class, id);
            if (a == null) return false;

            a.setNombre(nombre);
            a.setCategoria(categoria);
            a.setCantidad(cantidad);
            a.setFechaCaducidad(fechaCaducidad);

            em.merge(a);
            em.getTransaction().commit();
            return true;
        } finally {
            em.close();
        }
    }
}
