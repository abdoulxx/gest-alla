package ci.iua.gestionetd.web;

import ci.iua.gestionetd.model.Etudiant;
import ci.iua.gestionetd.model.Note;
import ci.iua.gestionetd.service.EtudiantService;
import ci.iua.gestionetd.service.NoteService;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class NoteServlet extends HttpServlet {
    private final NoteService noteService = new NoteService();
    private final EtudiantService etuService = new EtudiantService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("etudiantId");
        if (idStr == null) {
            resp.sendRedirect(req.getContextPath() + "/etudiants");
            return;
        }
        Long etudiantId = Long.valueOf(idStr);
        Etudiant etu = etuService.findById(etudiantId);
        List<Note> notes = noteService.listByEtudiant(etudiantId);
        Double moyenne = noteService.calculerMoyenne(etudiantId);
        req.setAttribute("etudiant", etu);
        req.setAttribute("notes", notes);
        req.setAttribute("moyenne", moyenne);
        req.getRequestDispatcher("/WEB-INF/jsp/notes.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long etudiantId = Long.valueOf(req.getParameter("etudiantId"));
        String matiere = req.getParameter("matiere");
        Double valeur = Double.valueOf(req.getParameter("valeur"));
        noteService.addNote(etudiantId, matiere, valeur);
        resp.sendRedirect(req.getContextPath() + "/notes?etudiantId=" + etudiantId);
    }
}
