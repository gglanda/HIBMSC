package entities;
@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "canciones")
public class Cancione {
@jakarta.persistence.Id
@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
@jakarta.persistence.Column(name = "id_cancion", nullable = false)
private java.lang.Integer id;

@jakarta.persistence.Column(name = "titulo", nullable = false, length = 150)
private java.lang.String titulo;

@jakarta.persistence.Column(name = "duracion_segundos", nullable = false)
private java.lang.Integer duracionSegundos;

@jakarta.persistence.Column(name = "genero", length = 50)
private java.lang.String genero;

@jakarta.persistence.Column(name = "fecha_lanzamiento")
private java.time.LocalDate fechaLanzamiento;

@jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY, optional = false)
@org.hibernate.annotations.OnDelete(action = org.hibernate.annotations.OnDeleteAction.CASCADE)
@jakarta.persistence.JoinColumn(name = "id_artista", nullable = false)
private entities.Artista idArtista;

public java.lang.Integer getId() {
  return id;
}public void setId(java.lang.Integer id) {
  this.id = id;
}

public java.lang.String getTitulo() {
  return titulo;
}public void setTitulo(java.lang.String titulo) {
  this.titulo = titulo;
}

public java.lang.Integer getDuracionSegundos() {
  return duracionSegundos;
}public void setDuracionSegundos(java.lang.Integer duracionSegundos) {
  this.duracionSegundos = duracionSegundos;
}

public java.lang.String getGenero() {
  return genero;
}public void setGenero(java.lang.String genero) {
  this.genero = genero;
}

public java.time.LocalDate getFechaLanzamiento() {
  return fechaLanzamiento;
}public void setFechaLanzamiento(java.time.LocalDate fechaLanzamiento) {
  this.fechaLanzamiento = fechaLanzamiento;
}

public entities.Artista getIdArtista() {
  return idArtista;
}public void setIdArtista(entities.Artista idArtista) {
  this.idArtista = idArtista;
}

}