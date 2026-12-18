package dtos;

import java.time.LocalDate;

public class OyenteDTO {
    private Integer id_oyente;
    private String nombre_usuario;
    private String email;
    private String pais;
    private LocalDate fecha_registro;

    public Integer getId_oyente() {
        return id_oyente;
    }

    public void setId_oyente(Integer id_oyente) {
        this.id_oyente = id_oyente;
    }

    public String getNombre_usuario() {
        return nombre_usuario;
    }

    public void setNombre_usuario(String nombre_usuario) {
        this.nombre_usuario = nombre_usuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public LocalDate getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(LocalDate fecha_registro) {
        this.fecha_registro = fecha_registro;
    }
}
