package daos;

public class ArtistaDAO {

// Representa una fila de la tabla clientes.

    private Integer id_artista;
    private String nombre;
    private String pais;
    private String fecha_registro;

    public ArtistaDAO() {
    }

    public Integer getId_artista() {
        return id_artista;
    }

    public ArtistaDAO setId_artista(Integer id_artista) {
        this.id_artista = id_artista;
        return this;
    }

    public String getNombre() {
        return nombre;
    }

    public ArtistaDAO setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public String getPais() {
        return pais;
    }

    public ArtistaDAO setPais(String pais) {
        this.pais = pais;
        return this;
    }

    public String getFecha_registro() {
        return fecha_registro;
    }

    public ArtistaDAO setFecha_registro(String fecha_registro) {
        this.fecha_registro = fecha_registro;
        return this;
    }
}