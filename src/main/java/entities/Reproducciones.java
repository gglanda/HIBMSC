package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;

@Entity
@Table(name = "reproducciones")
public class Reproducciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reproduccion", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "id_oyente", nullable = false)
    private Oyentes idOyente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "id_cancion", nullable = false)
    private Canciones idCancion;

    @ColumnDefault("current_timestamp()")
    @Column(name = "fecha_reproduccion")
    private Instant fechaReproduccion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Oyentes getIdOyente() {
        return idOyente;
    }

    public void setIdOyente(Oyentes idOyente) {
        this.idOyente = idOyente;
    }

    public Canciones getIdCancion() {
        return idCancion;
    }

    public void setIdCancion(Canciones idCancion) {
        this.idCancion = idCancion;
    }

    public Instant getFechaReproduccion() {
        return fechaReproduccion;
    }

    public void setFechaReproduccion(Instant fechaReproduccion) {
        this.fechaReproduccion = fechaReproduccion;
    }

}