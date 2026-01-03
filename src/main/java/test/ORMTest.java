package test;

import java.sql.Date;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import modelo.entidades.Alimento;

public class ORMTest {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("persistencia");
		EntityManager em = emf.createEntityManager();
		
		//Insertar
		Alimento carne = new Alimento("Zanahoria", "Verdura", 20, Date.valueOf("2026-03-15"));
		
		em.getTransaction().begin();
		em.persist(carne);
		em.getTransaction().commit();
	}
}
