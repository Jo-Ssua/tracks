package org.example.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.context.AppContext;
import org.example.entity.Artist;
import org.example.entity.Track;
import org.example.service.ArtistService;
import org.example.service.Impl.ArtistServiceImpl;
import org.example.service.Impl.TrackServiceImpl;
import org.example.service.TrackService;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/music")
public class MusicServlet extends HttpServlet {

    private ArtistService artistService;
    private TrackService trackService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        artistService = AppContext.getContext().getBean(ArtistServiceImpl.class);
        trackService = AppContext.getContext().getBean(TrackServiceImpl.class);

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        InputStream is = getClass().getClassLoader().getResourceAsStream("index.html");
        String content = new String(is.readAllBytes());

        StringBuilder artist =  new StringBuilder();

        for (Artist a : artistService.getAllArtists()){
            artist.append("<p>")
                    .append("ID: ").append(a.getId())
                    .append(" |  Name: ").append(a.getName())
                    .append(" | Nationality: ").append(a.getNationality())
                    .append("<p>");
        }

        StringBuilder tracksHtml =  new StringBuilder();
        for (Track t : trackService.getAllTracks()){

            tracksHtml.append("<div style='margin-bottom:10px;'>");

            tracksHtml.append("<b>")
                    .append("ID: ").append(t.getId())
                    .append(" | Title: ").append(t.getTitle())
                    .append(" | Genre: ").append(t.getGenre())
                    .append(" | Duration: ").append(t.getDuration())
                    .append(" | Album: ").append(t.getAlbumTitle())
                    .append("</b>");

            tracksHtml.append("<br/>Artists: ");

            if (t.getArtists() != null && !t.getArtists().isEmpty()) {
                for (Artist a : t.getArtists()) {
                    tracksHtml.append(a.getName())
                            .append(" (ID:")
                            .append(a.getId())
                            .append(") ");
                }
            } else {
                tracksHtml.append("No artists");
            }

            tracksHtml.append("</div>");

        }
        content = content.replace("{{ARTISTS}}", artist.toString());
        content = content.replace("{{TRACKS}}", tracksHtml.toString());

        resp.getWriter().println(content);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action");

        switch (action) {
            case "addArtist":
                String name = req.getParameter("name");
                int id = Integer.parseInt(req.getParameter("id"));
                String nationality = req.getParameter("nationality");

                System.out.println(nationality);

                Artist artist = new Artist();
                artist.setName(name);
                artist.setId(id);
                artist.setNationality(nationality);
                artistService.addArtist(artist);

                break;

            case "addTrack":
                int trackId = Integer.parseInt(req.getParameter("id"));
                String title = req.getParameter("title");
                String genre = req.getParameter("genre");
                int duration = Integer.parseInt(req.getParameter("duration"));
                String albumTitle = req.getParameter("albumTitle");

                String artistIdsRaw = req.getParameter("artistIds");



                List<Integer> ids = new ArrayList<>();

                String[] artistIds = artistIdsRaw.split(",");
                for (String artistId : artistIds) {
                    ids.add(Integer.parseInt(artistId));
                }


                Track track = new Track();
                track.setId(trackId);
                track.setTitle(title);
                track.setGenre(genre);
                track.setDuration(duration);
                track.setAlbumTitle(albumTitle);

                trackService.addTrack(track,ids);

                break;

            case "deleteArtist":
                int artistId = Integer.parseInt(req.getParameter("id"));
                artistService.deleteArtistById(artistId);
                break;

            case "deleteTrack":
                int idTrack = Integer.parseInt(req.getParameter("id"));
                trackService.deleteTrackById(idTrack);
                break;

        }
        resp.sendRedirect("./music");
    }
}
