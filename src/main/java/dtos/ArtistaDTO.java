package dtos;

import java.time.Instant;

public class ArtistaDTO {



    private Integer id_artista;
    private String nombre;
    private String pais;
    private Instant fecha_registro;

    public Integer getId_artista() {
        return id_artista;
    }

    public void setId_artista(Integer id_artista) {
        this.id_artista = id_artista;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public Instant getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Instant fecha_registro) {
        this.fecha_registro = fecha_registro;
    }
}
