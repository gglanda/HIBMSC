package archivos;

import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "usuario")
public class Usuario {

        private int id;
        private String nombre;
        private int edad;
        private boolean activo;

        // Constructor vacío obligatorio para JAXB
        public Usuario() {}

        @XmlAttribute
        public int getId() {
                return id;
        }

        public void setId(int id) {
                this.id = id;
        }

        @XmlElement
        public String getNombre() {
                return nombre;
        }

        public void setNombre(String nombre) {
                this.nombre = nombre;
        }

        @XmlElement
        public int getEdad() {
                return edad;
        }

        public void setEdad(int edad) {
                this.edad = edad;
        }

        @XmlElement
        public boolean isActivo() {
                return activo;
        }

        public void setActivo(boolean activo) {
                this.activo = activo;
        }
}