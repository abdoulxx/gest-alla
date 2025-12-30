package ci.iua.gestionetd.api;

import ci.iua.gestionetd.model.Note;
import ci.iua.gestionetd.service.NoteService;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/etudiants/{id}")
public class NotesResource {
    private final NoteService noteService = new NoteService();

    @GET
    @Path("/notes")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Note> notes(@PathParam("id") Long id) {
        return noteService.listByEtudiant(id);
    }

    @GET
    @Path("/moyenne")
    @Produces(MediaType.APPLICATION_JSON)
    public Double moyenne(@PathParam("id") Long id) {
        return noteService.calculerMoyenne(id);
    }
}
