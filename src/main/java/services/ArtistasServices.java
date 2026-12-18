package services;

import dtos.ArtistaDTO;
import entities.Artistas;
import entities.Canciones;
import repositories.ArtistasRepositorio;

import java.util.List;

public class ArtistasServices {


    ArtistasRepositorio artistaRepositorio = new ArtistasRepositorio();

    public List<Canciones> getCancionesPorArtista(Artistas artista) {
        List<Canciones>  cancionesList=null;

        try {
            cancionesList =  artistaRepositorio.getCancionesPorArtista(artista);
        } catch (Exception e) {
        }
        return cancionesList;
    }

    public List<String> codArtistas() throws Exception{
        ArtistasRepositorio artistasRepositorio = new ArtistasRepositorio();
        return artistasRepositorio.getCodArtistas();
    }

    public Artistas selectArtistaPorId(Integer id) {
        Artistas ArtistasAux =null;
        try {
            ArtistasAux = artistaRepositorio.selectArtistaPorId(id);
        } catch (Exception e) {
        }
        return ArtistasAux;
    }

    public boolean insertarArtista(ArtistaDTO artistaDTO) {
        Boolean ArtistaOK =false;
        try {
            ArtistaOK = artistaRepositorio.insertarArtistaDAO(artistaDTO);
        } catch (Exception e) {

        }
        return ArtistaOK;
    }

    public boolean updateArtista(ArtistaDTO artistaDTO) {
        Boolean ArtistaOK =false;
        try {
            ArtistaOK = artistaRepositorio.updateArtistaDAO(artistaDTO);
        } catch (Exception e) {
        }
        return ArtistaOK;
    }

    public boolean borrarArtista(ArtistaDTO artistaDTO) {
        try {
            return artistaRepositorio.borrarArtistaEntity(artistaDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }



}
