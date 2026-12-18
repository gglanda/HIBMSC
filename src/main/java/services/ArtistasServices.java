package services;

import dtos.ArtistaDTO;
import entities.Artistas;
import entities.Canciones;
import repositories.ArtistasRepositorio;

import java.util.List;

public class ArtistasServices {


    ArtistasRepositorio artistaRepositorio = new ArtistasRepositorio();

    public List<Canciones> getCancionesPorArtista(Artistas artista) {
        try {
            List<Canciones> cancionesList =  artistaRepositorio.getCancionesPorArtista(artista);
            return cancionesList;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> codArtistas() throws Exception{
        ArtistasRepositorio artistasRepositorio = new ArtistasRepositorio();
        return artistasRepositorio.getCodArtistas();
    }

    public Artistas selectArtistaPorId(Integer id) {
        try {
            return artistaRepositorio.selectArtistaPorId(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean insertarArtista(ArtistaDTO artistaDTO) {
        try {
            return artistaRepositorio.insertarArtistaDAO(artistaDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean updateArtista(ArtistaDTO artistaDTO) {
        try {
            return artistaRepositorio.updateArtistaDAO(artistaDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean borrarArtista(ArtistaDTO artistaDTO) {
        try {
            return artistaRepositorio.borrarArtistaEntity(artistaDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }



}
