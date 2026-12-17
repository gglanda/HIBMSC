package dtos;

import java.time.LocalDate;

public class CancionesDTO {


    private Integer id_cancion;
    private String titulo;
    private int duracion_segundos;
    private String genero;
    private LocalDate fecha_lanzamiento;
    private int id_artista;

    public Integer getId_cancion() {
        return id_cancion;
    }

    public CancionesDTO setId_cancion(Integer id_cancion) {
        this.id_cancion = id_cancion;
        return this;
    }

    public String getTitulo() {
        return titulo;
    }

    public CancionesDTO setTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public int getDuracion_segundos() {
        return duracion_segundos;
    }

    public CancionesDTO setDuracion_segundos(int duracion_segundos) {
        this.duracion_segundos = duracion_segundos;
        return this;
    }

    public String getGenero() {
        return genero;
    }

    public CancionesDTO setGenero(String genero) {
        this.genero = genero;
        return this;
    }

    public LocalDate getFecha_lanzamiento() {
        return fecha_lanzamiento;
    }

    public CancionesDTO setFecha_lanzamiento(LocalDate fecha_lanzamiento) {
        this.fecha_lanzamiento = fecha_lanzamiento;
        return this;
    }

    public int getId_artista() {
        return id_artista;
    }

    public CancionesDTO setId_artista(int id_artista) {
        this.id_artista = id_artista;
        return this;
    }
}
