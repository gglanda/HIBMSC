package repositories;

import database.EmfSingleton;

import dtos.ArtistaDTO;
import entities.Artistas;
import entities.Canciones;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class ArtistasRepositorio {

    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();

    public Artistas selectArtistaPorNombre(String nombre) {
        EntityManager em = emf.createEntityManager();
        try {
            Query selectArtista = em.createQuery("from Artistas a where a.nombre like :nombreArtista");
            selectArtista.setParameter("nombreArtista", nombre);

            List<Artistas> artistas = selectArtista.getResultList();
            if (artistas.isEmpty()) {
                return null;
            }
            return artistas.getFirst();
        } finally {
            em.close();
        }
    }

    public Artistas selectArtistaPorId(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Artistas.class, id);
        } finally {
            em.close();
        }
    }

    public List<Canciones> getCancionesPorArtista(Artistas pArtista) {
        EntityManager em = emf.createEntityManager();
        try {
            Query selectCanciones = em.createQuery("from Canciones c where c.idArtista.nombre like :ArtistaId");
            selectCanciones.setParameter("ArtistaId", pArtista.getNombre());
            return selectCanciones.getResultList();
        } finally {
            em.close();
        }
    }

    public boolean insertarArtistaDAO(ArtistaDTO artistaDTO) throws Exception {
        boolean insertOK = false;
        EntityManager em = emf.createEntityManager();
        //como voy a modificar la base de datos necesito transacción
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Artistas artistas = new Artistas();
            artistas.setNombre(artistaDTO.getNombre());
            artistas.setPais(artistaDTO.getPais());
            artistas.setFechaRegistro(Instant.now());
            em.persist(artistas);
            tx.commit();
            insertOK = true;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
        return insertOK;
    }

    public boolean updateArtistaDAO(ArtistaDTO artistaDTO) throws Exception {
        boolean updateOK = false;
        //necesito recuperar el artista a modificar dentro del contexto para poder volcar los cambios
        //en la base de datos dentro del contexto que los modifica
        EntityManager em = emf.createEntityManager();
        //como voy a modificar la base de datos necesito transacción
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            //se busca por id, porque el nombre puede cambiar y no es un campo único
            Artistas artistas = em.find(Artistas.class, artistaDTO.getId_artista());
            if (artistas != null) {
                artistas.setNombre(artistaDTO.getNombre());
                artistas.setPais(artistaDTO.getPais());
                tx.commit();
                updateOK = true;
            } else {
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
        return updateOK;
    }

    public boolean borrarArtistaEntity(ArtistaDTO artistaDTO) throws Exception {
        boolean borradoOK = false;
        EntityManager em = emf.createEntityManager();
        //como voy a modificar la base de datos necesito transacción
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Artistas artistas = em.find(Artistas.class, artistaDTO.getId_artista());
            if (artistas != null) {
                //borrado en cascada de las canciones del artista
                em.createQuery("delete from Canciones c where c.idArtista.id = :idArtista")
                        .setParameter("idArtista", artistas.getId())
                        .executeUpdate();
                em.remove(artistas);
                tx.commit();
                borradoOK = true;
            } else {
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
        return borradoOK;
    }

    public List<String> getCodArtistas() {
        EntityManager em = emf.createEntityManager();
        try {
            Query selectArtistas = em.createQuery("from Artistas a order by a.id");
            List<Artistas> artistas = selectArtistas.getResultList();

            List<String> codigos = new ArrayList<>();
            for (Artistas artista : artistas) {
                codigos.add(artista.getId() + " - " + artista.getNombre());
            }
            return codigos;
        } finally {
            em.close();
        }
    }
}
