package repositories;

import daos.ArtistaDAO;
import database.EmfSingleton;

import dtos.ArtistaDTO;
import entities.Artista;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;

import static java.lang.IO.println;

public class ArtistaRepositorio {

    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();

    public Artista selectArtista(ArtistaDTO artistaDTO) {
        Artista artista = new Artista();

        //empezamos nuevo contexto para recuperar el artista
        EntityManager em = emf.createEntityManager();
        Query selectArtista = em.createQuery("from artistas a where a.artista.nombre like :nombreArtista");
        selectArtista.setParameter("nombreArtista", ArtistaDTO.getNombre());

        artista = (Artista) selectArtista.getSingleResultOrNull();
        println("espera");
        return artista;
    }
}
