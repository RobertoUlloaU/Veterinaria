/**
 * La clase Entidad es la clase base que representa una entidad genérica con un identificador único.
 * Otras clases pueden heredar de esta para aprovechar la funcionalidad común relacionada con el identificador.
 */
public class Entidad {
    private int id;

    /**
     * Constructor de la clase Entidad.
     * @param id Identificador único asignado a la entidad.
     */
    public Entidad(int id) {
        this.id = id;
    }

    /**
     * Obtiene el identificador único de la entidad.
     * @return Identificador único de la entidad.
     */
    public int getId() {
        return id;
    }

    /**
     * Establece un nuevo identificador único para la entidad.
     * @param id Nuevo identificador único que se asignará a la entidad.
     */
    public void setId(int id) {
        this.id = id;
    }
}