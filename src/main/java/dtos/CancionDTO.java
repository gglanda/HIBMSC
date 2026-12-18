package dtos;

import java.time.LocalDate;

public class CancionDTO {


    private Integer id_cancion;
    private String titulo;
    private int duracion_segundos;
    private String genero;
    private LocalDate fecha_lanzamiento;
    private int id_artista;

    public Integer getId_cancion() {
        return id_cancion;
    }

    public CancionDTO setId_cancion(Integer id_cancion) {
        this.id_cancion = id_cancion;
        return this;
    }

    public String getTitulo() {
        return titulo;
    }

    public CancionDTO setTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public int getDuracion_segundos() {
        return duracion_segundos;
    }

    public CancionDTO setDuracion_segundos(int duracion_segundos) {
        this.duracion_segundos = duracion_segundos;
        return this;
    }

    public String getGenero() {
        return genero;
    }

    public CancionDTO setGenero(String genero) {
        this.genero = genero;
        return this;
    }

    public LocalDate getFecha_lanzamiento() {
        return fecha_lanzamiento;
    }

    public CancionDTO setFecha_lanzamiento(LocalDate fecha_lanzamiento) {
        this.fecha_lanzamiento = fecha_lanzamiento;
        return this;
    }

    public int getId_artista() {
        return id_artista;
    }

    public CancionDTO setId_artista(int id_artista) {
        this.id_artista = id_artista;
        return this;
    }
}
