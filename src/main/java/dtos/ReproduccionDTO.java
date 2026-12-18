package dtos;

import java.time.LocalDate;

public class ReproduccionDTO {
    private Integer id_reproduccion;
    private Integer id_oyente;
    private Integer id_cancion;
    private LocalDate fecha_reproduccion;

    public LocalDate getFecha_reproduccion() {
        return fecha_reproduccion;
    }

    public void setFecha_reproduccion(LocalDate fecha_reproduccion) {
        this.fecha_reproduccion = fecha_reproduccion;
    }

    public Integer getId_cancion() {
        return id_cancion;
    }

    public void setId_cancion(Integer id_cancion) {
        this.id_cancion = id_cancion;
    }

    public Integer getId_oyente() {
        return id_oyente;
    }

    public void setId_oyente(Integer id_oyente) {
        this.id_oyente = id_oyente;
    }

    public Integer getId_reprodcucion() {
        return id_reproduccion;
    }

    public void setId_reprodcucion(Integer id_reprodcucion) {
        this.id_reproduccion = id_reprodcucion;
    }
}
