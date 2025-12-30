package ci.iua.gestionetd.service;

import ci.iua.gestionetd.model.Etudiant;
import ci.iua.gestionetd.model.Note;
import ci.iua.gestionetd.repository.EtudiantRepository;
import ci.iua.gestionetd.repository.NoteRepository;

import java.util.List;

public class NoteService {
    private final NoteRepository noteRepo = new NoteRepository();
    private final EtudiantRepository etuRepo = new EtudiantRepository();

    public Note addNote(Long etudiantId, String matiere, Double valeur) {
        Etudiant e = etuRepo.findById(etudiantId);
        if (e == null) return null;
        Note n = new Note(e, matiere, valeur);
        return noteRepo.save(n);
    }

    public List<Note> listByEtudiant(Long etudiantId) {
        return noteRepo.findByEtudiant(etudiantId);
    }

    public Double calculerMoyenne(Long etudiantId) {
        List<Note> notes = listByEtudiant(etudiantId);
        if (notes.isEmpty()) return null;
        return notes.stream().mapToDouble(Note::getValeur).average().orElse(Double.NaN);
    }
}
