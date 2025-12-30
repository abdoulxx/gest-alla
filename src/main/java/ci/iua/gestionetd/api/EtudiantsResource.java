package ci.iua.gestionetd.api;

import ci.iua.gestionetd.model.Etudiant;
import ci.iua.gestionetd.service.EtudiantService;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/etudiants")
public class EtudiantsResource {
    private final EtudiantService service = new EtudiantService();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Etudiant> list() {
        return service.findAll();
    }
}
