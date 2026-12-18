package daos;


import java.sql.Date;

public class CancionesDAO {
    private Integer id_cancion;
    private String titulo;
    private Integer duracion_segundos;
    private String genero;
    private Date fecha_lanzamiento;
    private Integer id_artista;

    public CancionesDAO(){
    };

    public Integer getId_cancion() {
        return id_cancion;
    }

    public CancionesDAO setId_cancion(Integer id_cancion) {
        this.id_cancion = id_cancion;
        return this;
    }

    public String getTitulo() {
        return titulo;
    }

    public CancionesDAO setTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public Integer getDuracion_segundos() {
        return duracion_segundos;
    }

    public CancionesDAO setDuracion_segundos(Integer duracion_segundos) {
        this.duracion_segundos = duracion_segundos;
        return this;
    }

    public String getGenero() {
        return genero;
    }

    public CancionesDAO setGenero(String genero) {
        this.genero = genero;
        return this;
    }

    public Date getFecha_lanzamiento() {
        return fecha_lanzamiento;
    }

    public CancionesDAO setFecha_lanzamiento(Date fecha_lanzamiento) {
        this.fecha_lanzamiento = fecha_lanzamiento;
        return this;
    }

    public Integer getId_artista() {
        return id_artista;
    }

    public CancionesDAO setId_artista(Integer id_artista) {
        this.id_artista = id_artista;
        return this;
    }
}
