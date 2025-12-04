// Archivo: Persona.java
// Esta clase representa a una persona con sus atributos

public class Persona {
    private String nombre;
    private String apellido;
    private String genero;

    // Constructor vacío
    public Persona() {
    }

    // Constructor con parámetros
    public Persona(String nombre, String apellido, String genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.genero = genero;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    // Método toString para mostrar información
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", genero='" + genero + '\'' +
                '}';
    }

    // Método para convertir a formato CSV
    public String toCSV() {
        return nombre + "," + apellido + "," + genero;
    }

    // Método para crear Persona desde formato CSV
    public static Persona fromCSV(String linea) {
        String[] datos = linea.split(",");
        if (datos.length == 3) {
            return new Persona(datos[0], datos[1], datos[2]);
        }
        return null;
    }
}