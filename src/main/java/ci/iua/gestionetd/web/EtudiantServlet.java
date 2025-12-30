package ci.iua.gestionetd.web;

import ci.iua.gestionetd.model.Etudiant;
import ci.iua.gestionetd.service.EtudiantService;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class EtudiantServlet extends HttpServlet {
    private final EtudiantService service = new EtudiantService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Etudiant> list = service.findAll();
        req.setAttribute("etudiants", list);
        req.getRequestDispatcher("/WEB-INF/jsp/etudiants.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String method = req.getParameter("_method");
        if (method == null) method = "POST";
        switch (method) {
            case "PUT":
                Long idU = Long.valueOf(req.getParameter("id"));
                service.update(idU, req.getParameter("nom"), req.getParameter("prenom"), req.getParameter("email"));
                break;
            case "DELETE":
                Long idD = Long.valueOf(req.getParameter("id"));
                service.delete(idD);
                break;
            default:
                service.create(req.getParameter("nom"), req.getParameter("prenom"), req.getParameter("email"));
        }
        resp.sendRedirect(req.getContextPath() + "/etudiants");
    }
}
