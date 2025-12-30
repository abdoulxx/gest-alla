package ci.iua.gestionetd.service;

import ci.iua.gestionetd.model.Etudiant;
import ci.iua.gestionetd.repository.EtudiantRepository;
import java.util.List;

public class EtudiantService {
    private final EtudiantRepository repo = new EtudiantRepository();

    public Etudiant create(String nom, String prenom, String email) {
        Etudiant e = new Etudiant(nom, prenom, email);
        return repo.save(e);
    }

    public Etudiant update(Long id, String nom, String prenom, String email) {
        Etudiant e = repo.findById(id);
        if (e == null) return null;
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setEmail(email);
        return repo.save(e);
    }

    public void delete(Long id) { repo.delete(id); }
    public Etudiant findById(Long id) { return repo.findById(id); }
    public List<Etudiant> findAll() { return repo.findAll(); }
}
