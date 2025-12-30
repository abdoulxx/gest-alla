package ci.iua.gestionetd.repository;

import ci.iua.gestionetd.model.Note;
import ci.iua.gestionetd.util.JPAUtil;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class NoteRepository {
    public Note save(Note n) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (n.getId() == null) em.persist(n); else n = em.merge(n);
            em.getTransaction().commit();
            return n;
        } finally { em.close(); }
    }

    public List<Note> findByEtudiant(Long etudiantId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Note> q = em.createQuery("SELECT n FROM Note n WHERE n.etudiant.id = :id ORDER BY n.matiere", Note.class);
            q.setParameter("id", etudiantId);
            return q.getResultList();
        } finally { em.close(); }
    }
}
