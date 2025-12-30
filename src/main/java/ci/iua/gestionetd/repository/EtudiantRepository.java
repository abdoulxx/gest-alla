package ci.iua.gestionetd.repository;

import ci.iua.gestionetd.model.Etudiant;
import ci.iua.gestionetd.util.JPAUtil;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class EtudiantRepository {
    public Etudiant save(Etudiant e) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (e.getId() == null) em.persist(e); else e = em.merge(e);
            em.getTransaction().commit();
            return e;
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Etudiant e = em.find(Etudiant.class, id);
            if (e != null) em.remove(e);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public Etudiant findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { return em.find(Etudiant.class, id); } finally { em.close(); }
    }

    public List<Etudiant> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Etudiant> q = em.createQuery("SELECT e FROM Etudiant e ORDER BY e.nom, e.prenom", Etudiant.class);
            return q.getResultList();
        } finally { em.close(); }
    }
}
